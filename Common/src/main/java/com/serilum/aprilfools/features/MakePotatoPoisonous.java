package com.serilum.aprilfools.features;

import com.serilum.aprilfools.config.ConfigHandler;
import com.serilum.aprilfools.data.Variables;
import com.serilum.aprilfools.util.Util;
import com.natamus.collective.data.GlobalVariables;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class MakePotatoPoisonous {
	public static void init(ItemEntity itemEntity, ItemStack itemStack) {
		if (!Variables.potatoBlocksBroken.contains(itemEntity.blockPosition())) {
			return;
		}

		double potatoIsPoisonousChance = Util.setExtraAprilFoolsChance(ConfigHandler.chancePotatoCropDropsPoisonous);
		if (potatoIsPoisonousChance <= 0) {
			return;
		}

		if (GlobalVariables.random.nextDouble() > potatoIsPoisonousChance) {
			return;
		}

		ItemStack poisonousPotatoStack = new ItemStack(Items.POISONOUS_POTATO, itemStack.getCount());
		itemEntity.setItem(poisonousPotatoStack);
	}
}
