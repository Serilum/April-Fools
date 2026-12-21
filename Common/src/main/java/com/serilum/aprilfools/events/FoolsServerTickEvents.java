package com.serilum.aprilfools.events;

import com.serilum.aprilfools.data.Variables;
import com.serilum.aprilfools.util.Util;
import net.minecraft.server.MinecraftServer;

public class FoolsServerTickEvents {
	private static int serverTickDelay = 0;

	public static void onServerTick(MinecraftServer server) {
		Variables.potatoBlocksBroken.clear();

		if (serverTickDelay > 0) {
			serverTickDelay -= 1;
			return;
		}

		serverTickDelay = 36000;
		Variables.itIsAprilFoolsDay = Util.isAprilFoolsDay();
	}
}
