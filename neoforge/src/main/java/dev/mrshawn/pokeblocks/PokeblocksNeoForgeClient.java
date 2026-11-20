package dev.mrshawn.pokeblocks;

import dev.mrshawn.pokeblocks.client.NeoForgeChunkDollModel;
import dev.mrshawn.pokeblocks.client.PokeblocksClient;
import dev.mrshawn.pokeblocks.client.renderer.chunk.ChunkDollModel;
import dev.mrshawn.pokeblocks.registry.BlockRegistry;
import dev.mrshawn.pokeblocks.client.renderer.atlas.DollRenderBatch;
import dev.mrshawn.pokeblocks.client.renderer.atlas.DollTextureAtlas;
import dev.mrshawn.pokeblocks.integration.curios.CuriosIntegration;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.common.NeoForge;

@EventBusSubscriber(modid = PokeblocksCommon.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class PokeblocksNeoForgeClient {
    @SubscribeEvent
    public static void registerRenderers(final EntityRenderersEvent.RegisterRenderers event) {
        PokeblocksClient.registerRenderers(event::registerBlockEntityRenderer);
        PokeblocksClient.registerEntityRenderers(event::registerEntityRenderer);
    }

    // Chunk-mesh dolls: every pokedoll block state bakes to the doll model that reads the block entity
    // (see ChunkDollModel); the JSON model is only there to keep the model loader quiet.
    @SubscribeEvent
    public static void modifyBakingResult(final ModelEvent.ModifyBakingResult event) {
        ChunkDollModel.installFor(BlockRegistry.POKEDOLL_BLOCK.get(), NeoForgeChunkDollModel.INSTANCE, event.getModels()::put);
    }

    // Optional Curios support: register the doll's head-slot renderer only when Curios is installed.
    // The isLoaded() guard keeps the Curios-referencing CuriosIntegration class from being linked when
    // the mod is absent, so this class stays load-safe on a vanilla-NeoForge install.
    @SubscribeEvent
    public static void onClientSetup(final FMLClientSetupEvent event) {
        if (ModList.get().isLoaded("curios")) {
            event.enqueueWork(CuriosIntegration::registerRenderers);
        }
        // Draw the dolls' own vertex batch once per frame, right after vanilla's block-entity pass.
        NeoForge.EVENT_BUS.addListener((RenderLevelStageEvent stageEvent) -> {
            if (stageEvent.getStage() == RenderLevelStageEvent.Stage.AFTER_BLOCK_ENTITIES) DollRenderBatch.flush();
        });
    }

    // Re-scan client assets on every resource (re)load. The listener fires on the initial client resource
    // load (replacing the former one-shot scan in registerRenderers) and again whenever packs change
    // (including the server-pushed pack), so pack-added figurines/pokemon appear without a restart.
    @SubscribeEvent
    public static void registerReloadListeners(final RegisterClientReloadListenersEvent event) {
        event.registerReloadListener(
                (ResourceManagerReloadListener) resourceManager -> PokeblocksClient.reloadPokeblocksAssets());
        // The shared doll texture atlas (one render type for every placed doll), stitched on every
        // resource (re)load like vanilla's own atlases.
        event.registerReloadListener(DollTextureAtlas.get());
    }
}
