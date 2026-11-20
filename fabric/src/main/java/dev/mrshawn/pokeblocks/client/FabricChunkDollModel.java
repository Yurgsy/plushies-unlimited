package dev.mrshawn.pokeblocks.client;

import dev.mrshawn.pokeblocks.block.entity.DollRenderSnapshot;
import dev.mrshawn.pokeblocks.client.renderer.chunk.ChunkDollModel;
import dev.mrshawn.pokeblocks.client.renderer.chunk.StaticDollMesh;
import net.fabricmc.fabric.api.blockview.v2.FabricBlockView;
import net.fabricmc.fabric.api.renderer.v1.RendererAccess;
import net.fabricmc.fabric.api.renderer.v1.material.BlendMode;
import net.fabricmc.fabric.api.renderer.v1.material.RenderMaterial;
import net.fabricmc.fabric.api.renderer.v1.mesh.QuadEmitter;
import net.fabricmc.fabric.api.renderer.v1.model.FabricBakedModel;
import net.fabricmc.fabric.api.renderer.v1.render.RenderContext;
import net.fabricmc.fabric.api.util.TriState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

/**
 * Fabric half of the chunk-mesh doll path: the Fabric Rendering API hands us the compile region and the
 * position, the region hands back the doll's {@link DollRenderSnapshot} (published through
 * {@code RenderDataBlockEntity#getRenderData}, snapshotted on the main thread by Indigo/Sodium), and the
 * quads go out with a material that disables diffuse shading and AO because both are already baked into
 * the vertex colours. Sodium implements this API natively, so baked dolls batch like any block there too.
 */
public final class FabricChunkDollModel extends ChunkDollModel implements FabricBakedModel {

	public static final FabricChunkDollModel INSTANCE = new FabricChunkDollModel();

	@Nullable
	private static RenderMaterial cutout;
	@Nullable
	private static RenderMaterial translucent;

	private FabricChunkDollModel() {}

	@Override
	public boolean isVanillaAdapter() {
		return false;
	}

	@Override
	public void emitBlockQuads(BlockAndTintGetter blockView, BlockState state, BlockPos pos, Supplier<RandomSource> randomSupplier, RenderContext context) {
		Object data = ((FabricBlockView) blockView).getBlockEntityRenderData(pos);
		StaticDollMesh mesh = meshFor(data instanceof DollRenderSnapshot snapshot ? snapshot : null, state);
		if (mesh == null) return;

		RenderMaterial material = mesh.translucent() ? translucentMaterial() : cutoutMaterial();
		QuadEmitter emitter = context.getEmitter();
		for (BakedQuad quad : mesh.quads()) {
			emitter.fromVanilla(quad, material, null);
			emitter.emit();
		}
	}

	/** The item renders through the GeckoLib item renderer, never through this model. */
	@Override
	public void emitItemQuads(ItemStack stack, Supplier<RandomSource> randomSupplier, RenderContext context) {
	}

	private static RenderMaterial cutoutMaterial() {
		if (cutout == null) cutout = material(BlendMode.CUTOUT_MIPPED);
		return cutout;
	}

	private static RenderMaterial translucentMaterial() {
		if (translucent == null) translucent = material(BlendMode.TRANSLUCENT);
		return translucent;
	}

	private static RenderMaterial material(BlendMode blendMode) {
		return RendererAccess.INSTANCE.getRenderer().materialFinder()
				.blendMode(blendMode)
				.disableDiffuse(true)
				.ambientOcclusion(TriState.FALSE)
				.find();
	}
}
