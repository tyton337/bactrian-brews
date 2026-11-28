package com.tyton.bactrian_brews.mixin;

import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.CamelEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnimalEntity.class)
public abstract class AnimalEntityMixin {

  @Inject(method = "breed(Lnet/minecraft/server/world/ServerWorld;" +
      "Lnet/minecraft/entity/passive/AnimalEntity;" +
      "Lnet/minecraft/entity/passive/PassiveEntity;)V",
      at = @At("HEAD"))
  private void camelowner$ownBaby(ServerWorld world, AnimalEntity other,
                                  @Nullable PassiveEntity baby, CallbackInfo ci) {
    if (!(baby instanceof CamelEntity babyCamel)) return;

    AnimalEntity self = (AnimalEntity) (Object) this;
    ServerPlayerEntity breeder = self.getLovingPlayer();
    if (breeder == null) breeder = other.getLovingPlayer();

    if (breeder != null) {
      babyCamel.setOwnerUuid(breeder.getUuid());
      babyCamel.setTame(true);
    }
  }
}
