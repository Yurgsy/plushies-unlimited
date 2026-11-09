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
import net.neoforged.neoforge.client.ChunkRenderTypeSet;
import net.neoforged.neoforge.client.model.data.ModelData;
import net.neoforged.neoforge.client.model.data.ModelProperty;
import net.neoforged.neoforge.common.util.TriState;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * NeoForge half of the chunk-mesh doll path. The section compiler asks {@link #getModelData} with the
 * compile region, which is where the doll's {@link DollRenderSnapshot} is read off its block entity and
 * attached as model data; the quad and render-type queries then work from that snapshot alone, so the
 * worker never touches the block entity again. Sodium/Embeddium on NeoForge drive the same methods.
 */
public final class NeoForgeChunkDollModel extends ChunkDollModel {

	public static final NeoForgeChunkDollModel INSTANCE = new NeoForgeChunkDollModel();

	private static final ModelProperty<DollRenderSnapshot> SNAPSHOT = new ModelProperty<>();

	private NeoForgeChunkDollModel() {}

	@Override
	public ModelData getModelData(BlockAndTintGetter level, BlockPos pos, BlockState state, ModelData modelData) {
		DollRenderSnapshot snapshot = snapshotAt(level, pos);
		return snapshot == null ? modelData : modelData.derive().with(SNAPSHOT, snapshot).build();
	}

	@Override
	public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, RandomSource rand, ModelData data, @Nullable RenderType renderType) {
		if (side != null || state == null) return List.of();
		StaticDollMesh mesh = meshFor(data.get(SNAPSHOT), state);
		if (mesh == null) return List.of();
		if (renderType != null && renderType != layerOf(mesh)) return List.of();
		return mesh.quads();
	}

	@Override
	public ChunkRenderTypeSet getRenderTypes(BlockState state, RandomSource rand, ModelData data) {
		StaticDollMesh mesh = meshFor(data.get(SNAPSHOT), state);
		return mesh == null ? ChunkRenderTypeSet.none() : ChunkRenderTypeSet.of(layerOf(mesh));
	}

	/** Lighting is pre-baked into the vertex colours; AO on top would darken the doll twice. */
	@Override
	public TriState useAmbientOcclusion(BlockState state, ModelData data, RenderType renderType) {
		return TriState.FALSE;
	}

	@Override
	public TextureAtlasSprite getParticleIcon(ModelData data) {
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
