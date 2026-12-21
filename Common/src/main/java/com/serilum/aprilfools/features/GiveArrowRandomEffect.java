package com.serilum.aprilfools.features;

import com.serilum.aprilfools.config.ConfigHandler;
import com.serilum.aprilfools.util.Reference;
import com.serilum.aprilfools.util.Util;
import com.natamus.collective.data.GlobalVariables;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class GiveArrowRandomEffect {
	public static void init(Level level, Arrow arrow) {
		if (!(arrow.getOwner() instanceof Player)) {
			return;
		}

		if (arrow.getPickupItemStackOrigin().is(Items.TIPPED_ARROW)) {
			return;
		}

		double arrowHasRandomEffectChance = Util.setExtraAprilFoolsChance(ConfigHandler.chanceNormalArrowFiredHasRandomEffect);
		if (arrowHasRandomEffectChance <= 0) {
			return;
		}

		if (GlobalVariables.random.nextDouble() > arrowHasRandomEffectChance) {
			return;
		}

		Holder<MobEffect> mobEffectHolder = Util.getRandomMobEffect(level);
		if (mobEffectHolder != null) {
			arrow.addEffect(new MobEffectInstance(mobEffectHolder, Util.getArrowEffectDuration(mobEffectHolder.value())));
			arrow.addTag(Reference.MOD_ID + ".foolsarrow");
		}
	}
}
