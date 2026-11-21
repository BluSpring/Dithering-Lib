package net.lopymine.dl.dithering.vanilla;

import java.util.Locale;
import net.lopymine.dl.api.DitheringLibAPI;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;

public class VanillaDitheringTargets {

	public static boolean isTarget(@Nullable Identifier fragmentShader) {
		if (fragmentShader == null) {
			return false;
		}
		if (DitheringLibAPI.getInstance().getVanillaTargets().contains(fragmentShader)) {
			return true;
		}

		String name = fragmentShader.getPath().toLowerCase(Locale.ROOT);
		for (String target : DitheringLibAPI.getInstance().getVanillaStringTargets()) {
			if (target.endsWith("*")) {
				String substring = target.substring(0, target.length()-1);
				if (name.startsWith(substring)) {
					return true;
				}
			}
			if (target.startsWith("*")) {
				String substring = target.substring(1);
				if (name.endsWith(substring)) {
					return true;
				}
			}
			if (target.equals(name)) {
				return true;
			}
		}
		return false;
	}
}
