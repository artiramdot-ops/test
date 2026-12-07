package com.bliss.cobwebhead.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BipedEntityModel.class)
public abstract class BipedEntityModelMixin {
    @Shadow public ModelPart head;

    @Inject(method = "setAngles(Lnet/minecraft/client/render/entity/state/BipedEntityRenderState;)V", at = @At("TAIL"))
    private void cobwebheadrotation$rotateHead(BipedEntityRenderState state, CallbackInfo ci) {
        // Only affect the local player's player model, never zombies or other biped mobs.
        if (!(((Object) this) instanceof PlayerEntityModel)) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || !client.player.getMainHandStack().isOf(Items.COBWEB)) return;

        // A 180-degree pitch turns the head upside down toward the player's feet.
        this.head.pitch = (float) Math.PI;
        this.head.yaw = 0.0F;
        this.head.roll = 0.0F;
    }
}
