package net.mcreator.butchery.compat;

import java.io.File;
import java.io.IOException;
import java.net.JarURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

import net.mcreator.butchery.compat.neoforgeapi.api.distmarker.Dist;
import net.mcreator.butchery.compat.neoforgeapi.fml.common.EventBusSubscriber;

/**
 * Finds @EventBusSubscriber classes in the mod's own package tree so the
 * NeoForge-style annotation keeps working on Fabric.
 */
public final class ModClassScanner {
	private ModClassScanner() {
	}

	public static void registerEventSubscribers(String rootPackage, Dist side) {
		int classes = 0;
		int handlers = 0;
		for (String className : findClasses(rootPackage)) {
			try {
				Class<?> type = Class.forName(className, false, Thread.currentThread().getContextClassLoader());
				EventBusSubscriber annotation = type.getAnnotation(EventBusSubscriber.class);
				if (annotation == null || !includes(annotation.value(), side)) {
					continue;
				}
				handlers += EventBus.register(type);
				classes++;
			} catch (Throwable ignored) {
				// Classes that cannot be loaded (optional integrations) are simply skipped.
			}
		}
		net.mcreator.butchery.ButcheryMod.LOGGER.info("Registered {} event subscriber class(es), {} handler(s) for side {}", classes, handlers, side);
	}

	private static boolean includes(Dist[] values, Dist side) {
		for (Dist value : values) {
			if (value == side) {
				return true;
			}
		}
		return false;
	}

	private static List<String> findClasses(String packageName) {
		List<String> classes = new ArrayList<>();
		String path = packageName.replace('.', '/');
		ClassLoader loader = Thread.currentThread().getContextClassLoader();
		try {
			Enumeration<URL> roots = loader.getResources(path);
			while (roots.hasMoreElements()) {
				URL url = roots.nextElement();
				if ("file".equals(url.getProtocol())) {
					collectFromDirectory(new File(url.toURI()), packageName, classes);
				} else if ("jar".equals(url.getProtocol())) {
					JarURLConnection connection = (JarURLConnection) url.openConnection();
					try (JarFile jar = connection.getJarFile()) {
						Enumeration<JarEntry> entries = jar.entries();
						while (entries.hasMoreElements()) {
							JarEntry entry = entries.nextElement();
							String name = entry.getName();
							if (!entry.isDirectory() && name.startsWith(path + "/") && name.endsWith(".class")) {
								classes.add(name.substring(0, name.length() - 6).replace('/', '.'));
							}
						}
					}
				}
			}
		} catch (IOException | java.net.URISyntaxException e) {
			throw new RuntimeException("Failed to scan mod classes", e);
		}
		return classes;
	}

	private static void collectFromDirectory(File directory, String packageName, List<String> classes) {
		File[] files = directory.listFiles();
		if (files == null) {
			return;
		}
		for (File file : files) {
			if (file.isDirectory()) {
				collectFromDirectory(file, packageName + "." + file.getName(), classes);
			} else if (file.getName().endsWith(".class")) {
				classes.add(packageName + "." + file.getName().substring(0, file.getName().length() - 6));
			}
		}
	}
}
