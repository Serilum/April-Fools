package com.serilum.aprilfools.mixin;

import com.serilum.aprilfools.util.Reference;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = AbstractArrow.class, priority = 1001)
public abstract class AbstractArrowMixin {
	@Inject(method = "getPickupItem()Lnet/minecraft/world/item/ItemStack;", at = @At(value = "HEAD"), cancellable = true)
	protected void getPickupItem(CallbackInfoReturnable<ItemStack> cir) {
		if (!((Object)this instanceof Arrow arrow)) {
			return;
		}

		if (arrow.entityTags().contains(Reference.MOD_ID + ".foolsarrow")) {
			cir.setReturnValue(new ItemStack(Items.ARROW, 1));
		}
	}
}
