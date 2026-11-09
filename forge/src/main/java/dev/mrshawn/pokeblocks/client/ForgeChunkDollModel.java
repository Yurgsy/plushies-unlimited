package dev.mrshawn.pokeblocks.client;

import dev.mrshawn.pokeblocks.block.entity.DollRenderSnapshot;
import dev.mrshawn.pokeblocks.client.renderer.chunk.ChunkDollModel;
import dev.mrshawn.pokeblocks.client.renderer.chunk.StaticDollMesh;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.ChunkRenderTypeSet;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.client.model.data.ModelProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Forge half of the chunk-mesh doll path; identical in shape to the NeoForge one (the section compiler
 * asks {@link #getModelData} with the compile region, where the doll's {@link DollRenderSnapshot} is read
 * off its block entity, and every later query works from that snapshot alone).
 */
public final class ForgeChunkDollModel extends ChunkDollModel {

	public static final ForgeChunkDollModel INSTANCE = new ForgeChunkDollModel();

	private static final ModelProperty<DollRenderSnapshot> SNAPSHOT = new ModelProperty<>();

	private ForgeChunkDollModel() {}

	@Override
	public @NotNull ModelData getModelData(@NotNull BlockAndTintGetter level, @NotNull BlockPos pos, @NotNull BlockState state, @NotNull ModelData modelData) {
		DollRenderSnapshot snapshot = snapshotAt(level, pos);
		return snapshot == null ? modelData : modelData.derive().with(SNAPSHOT, snapshot).build();
	}

	@Override
	public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, @NotNull RandomSource rand, @NotNull ModelData data, @Nullable RenderType renderType) {
		if (side != null || state == null) return List.of();
		StaticDollMesh mesh = meshFor(data.get(SNAPSHOT), state);
		if (mesh == null) return List.of();
		if (renderType != null && renderType != layerOf(mesh)) return List.of();
		return mesh.quads();
	}

	@Override
	public ChunkRenderTypeSet getRenderTypes(@NotNull BlockState state, @NotNull RandomSource rand, @NotNull ModelData data) {
		StaticDollMesh mesh = meshFor(data.get(SNAPSHOT), state);
		return mesh == null ? ChunkRenderTypeSet.none() : ChunkRenderTypeSet.of(layerOf(mesh));
	}

	/** Lighting is pre-baked into the vertex colours; AO on top would darken the doll twice. */
	@Override
	public boolean useAmbientOcclusion(BlockState state, RenderType renderType) {
		return false;
	}

	@Override
	public TextureAtlasSprite getParticleIcon(@NotNull ModelData data) {
		DollRenderSnapshot snapshot = data.get(SNAPSHOT);
		if (snapshot != null) {
			StaticDollMesh mesh = meshFor(snapshot, null);
			if (mesh != null) return mesh.sprite();
		}
		return getParticleIcon();
	}

	private static RenderType layerOf(StaticDollMesh mesh) {
		return mesh.translucent() ? RenderType.translucent() : RenderType.cutoutMipped();
	}
}
