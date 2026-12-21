package com.serilum.aprilfools.util;

import com.serilum.aprilfools.config.ConfigHandler;
import com.serilum.aprilfools.data.Variables;
import com.natamus.collective.data.GlobalVariables;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.level.Level;

import org.jetbrains.annotations.Nullable;
import java.time.LocalDate;
import java.util.Optional;
import java.util.Set;

public class Util {
	public static boolean areAprilFoolsFeaturesEnabled() {
		if (!ConfigHandler.enableOnlyOnApril1st) {
			return true;
		}

		return Variables.itIsAprilFoolsDay;
	}

	public static boolean isAprilFoolsDay() {
		LocalDate today = LocalDate.now();
		return today.getMonthValue() == 4 && today.getDayOfMonth() == 1;
	}

	public static double setExtraAprilFoolsChance(double chance) {
		if (!Variables.itIsAprilFoolsDay) {
			return chance;
		}

		double multiplier = ConfigHandler.april1stChanceMultiplier;
		if (multiplier <= 0.0) {
			return chance;
		}

		return chance * multiplier;
	}

	public static boolean isIdleCatOrWolfSound(String rawName) {
		if (!rawName.startsWith("minecraft:entity.")) {
			return false;
		}

		String[] soundNameParts = rawName.split("\\.");
		if (soundNameParts.length != 3) {
			return false;
		}

		String soundEntityName = soundNameParts[1];
		if (!soundEntityName.contains("cat") && !soundEntityName.contains("wolf")) {
			return false;
		}

		return Variables.idleCatAndWolfSounds.contains(soundNameParts[2]);
	}

	public static @Nullable Holder<MobEffect> getRandomMobEffect(Level level) {
		Registry<MobEffect> mobEffectRegistry = level.registryAccess().lookupOrThrow(Registries.MOB_EFFECT);

		Optional<Holder.Reference<MobEffect>> mobEffectOptionalReference = mobEffectRegistry.get(getRandomSetElement(mobEffectRegistry.keySet()));
		return mobEffectOptionalReference.map(mobEffectReference -> mobEffectRegistry.wrapAsHolder(mobEffectReference.value())).orElse(null);

	}

	public static int getArrowEffectDuration(MobEffect mobEffect) {
		if (mobEffect.isInstantaneous()) {
			return 1;
		}

		return 200;
	}

	static <E> E getRandomSetElement(Set<E> set) {
		return set.stream().skip(GlobalVariables.random.nextInt(set.size())).findFirst().orElse(null);
	}
}
