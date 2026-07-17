package pb.ajneb97.utils;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.lang.reflect.Method;
import java.util.Optional;

/**
 * Reflection wrappers for optional soft-dependencies so the plugin can compile
 * and run without HolographicDisplays / TokenManager on the classpath.
 */
public final class SoftDependBridge {

	private SoftDependBridge() {}

	public static boolean hasHolographicDisplays() {
		return Bukkit.getPluginManager().getPlugin("HolographicDisplays") != null;
	}

	public static Object createHologram(Plugin plugin, Location location) {
		try {
			Class<?> api = Class.forName("com.gmail.filoghost.holographicdisplays.api.HologramsAPI");
			Method create = api.getMethod("createHologram", Plugin.class, Location.class);
			Object hologram = create.invoke(null, plugin, location);
			Object visibility = hologram.getClass().getMethod("getVisibilityManager").invoke(hologram);
			visibility.getClass().getMethod("setVisibleByDefault", boolean.class).invoke(visibility, true);
			return hologram;
		} catch (Throwable t) {
			Bukkit.getLogger().warning("[PaintballBattle] HolographicDisplays is not available; top holograms disabled.");
			return null;
		}
	}

	public static void appendTextLine(Object hologram, String text) {
		if (hologram == null) {
			return;
		}
		try {
			hologram.getClass().getMethod("appendTextLine", String.class).invoke(hologram, text);
		} catch (Throwable ignored) {
		}
	}

	public static void deleteHologram(Object hologram) {
		if (hologram == null) {
			return;
		}
		try {
			hologram.getClass().getMethod("delete").invoke(hologram);
		} catch (Throwable ignored) {
		}
	}

	public static Location getHologramLocation(Object hologram) {
		if (hologram == null) {
			return null;
		}
		try {
			return (Location) hologram.getClass().getMethod("getLocation").invoke(hologram);
		} catch (Throwable t) {
			return null;
		}
	}

	@SuppressWarnings("unchecked")
	public static long getTokens(Player player) {
		try {
			Object tokenManager = Bukkit.getPluginManager().getPlugin("TokenManager");
			if (tokenManager == null) {
				return 0L;
			}
			Object result = tokenManager.getClass().getMethod("getTokens", Player.class).invoke(tokenManager, player);
			if (result instanceof Optional) {
				Optional<?> opt = (Optional<?>) result;
				if (opt.isPresent() && opt.get() instanceof Number) {
					return ((Number) opt.get()).longValue();
				}
				return 0L;
			}
			if (result instanceof Number) {
				return ((Number) result).longValue();
			}
		} catch (Throwable ignored) {
		}
		return 0L;
	}

	public static void removeTokens(Player player, long amount) {
		try {
			Object tokenManager = Bukkit.getPluginManager().getPlugin("TokenManager");
			if (tokenManager == null) {
				return;
			}
			tokenManager.getClass().getMethod("removeTokens", Player.class, long.class)
					.invoke(tokenManager, player, amount);
		} catch (Throwable ignored) {
		}
	}
}
