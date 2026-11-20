package dev.mrshawn.pokeblocks.mixin;

import dev.mrshawn.pokeblocks.client.phone.DigSiteParticles;
import dev.mrshawn.pokeblocks.client.trapped.DollSurgeryHarness;
import dev.mrshawn.pokeblocks.client.bench.DollWallBenchmark;
import dev.mrshawn.pokeblocks.client.bench.ItemCenteringCheck;
import dev.mrshawn.pokeblocks.client.renderer.chunk.DollRenderModes;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Client tick hook for the phone dig-site guide particles (and the other per-tick client jobs that hang
 * off it: doll render-mode flips, the surgery harness). A common client mixin (declared in the
 * mixin config's "client" array) so all three loaders share one hook instead of three loader-native
 * ClientTickEvent registrations — same approach as the server-side ServerTickMixin.
 */
@Mixin(Minecraft.class)
public abstract class PhoneClientTickMixin {

	@Inject(method = "tick", at = @At("TAIL"))
	private void pokeblocks$tickDigSiteParticles(CallbackInfo ci) {
		DigSiteParticles.tick((Minecraft) (Object) this);
		// Chunk-mesh dolls: flip dolls between the chunk mesh and the live renderer as they start/stop moving.
		DollRenderModes.tick((Minecraft) (Object) this);
		// Dormant unless tools/surgery_check.py armed it (pokeblocks-surgery-check.json).
		DollSurgeryHarness.tick((Minecraft) (Object) this);
		// Dormant unless tools/doll_wall_bench.py armed it (pokeblocks-doll-wall-bench.json).
		DollWallBenchmark.tick((Minecraft) (Object) this);
		// Dormant unless tools/item_centering_check.py armed it (pokeblocks-item-centering-check.json).
		ItemCenteringCheck.tick((Minecraft) (Object) this);
	}
}
