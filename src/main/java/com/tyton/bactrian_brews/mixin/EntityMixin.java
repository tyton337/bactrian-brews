package com.tyton.bactrian_brews.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.CamelEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {

  @Inject(method = "startRiding(Lnet/minecraft/entity/Entity;Z)Z", at = @At("RETURN"))
  private void bactrian_brews$claimCamel(Entity mount, boolean force, CallbackInfoReturnable<Boolean> cir) {
    if (!cir.getReturnValueZ()) return;
    if ((Object) this instanceof ServerPlayerEntity player
        && mount instanceof CamelEntity camel
        && camel.getOwnerUuid() == null) {
      camel.bondWithPlayer(player);
    }
  }
}