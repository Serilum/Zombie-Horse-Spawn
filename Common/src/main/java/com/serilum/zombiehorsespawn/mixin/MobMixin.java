package com.serilum.zombiehorsespawn.mixin;

import com.serilum.zombiehorsespawn.config.ConfigHandler;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.equine.ZombieHorse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Mob.class, priority = 1001)
public class MobMixin {
	@Inject(method = "burnUndead()V", at = @At(value = "HEAD"), cancellable = true)
	private void burnUndead(CallbackInfo ci) {
		if (ConfigHandler.shouldBurnZombieHorsesInDaylight) {
			return;
		}

		if ((Object)this instanceof ZombieHorse) {
			ci.cancel();
		}
	}
}
