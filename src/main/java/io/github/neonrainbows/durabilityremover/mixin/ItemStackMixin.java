/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.durabilityremover.mixin;

import io.github.neonrainbows.durabilityremover.config.ServerConfig;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ItemStack.class)
public abstract class ItemStackMixin {
    @Shadow
    public abstract Item getItem();

    @Inject(method = "setDamageValue", at = @At("HEAD"), cancellable = true)
    public void applyDamage(int p_41722_, CallbackInfo ci) {
        if (!ServerConfig.items.contains(this.getItem())) {
            ItemStack stack = (ItemStack) (Object) this;

            this.getItem().setDamage(stack, 0);
            ci.cancel();
        }
    }
}
