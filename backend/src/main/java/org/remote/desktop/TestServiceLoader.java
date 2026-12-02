package org.remote.desktop;

import org.desktop.remote.mode.GpadOsActionModule;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

public class TestServiceLoader {
    public static void main(String[] args) {
        try {
            System.out.println("Current working directory: " + System.getProperty("user.dir"));
            ClassLoader pluginClassLoader = loadPlugins();
            System.out.println("Plugin classloader: " + pluginClassLoader);
            System.out.println("Interface classloader: " + GpadOsActionModule.class.getClassLoader());

            // Debug: Check JPMS module status
            System.out.println("Interface module: " + GpadOsActionModule.class.getModule().getName());
            System.out.println("Is interface module named: " + GpadOsActionModule.class.getModule().isNamed());

            // Debug: Read service file manually
            List<String> providerClasses = new ArrayList<>();
            try {
                URL serviceFile = pluginClassLoader.getResource("META-INF/services/org.desktop.remote.module.winder.GpadOsActionModule");
                if (serviceFile != null) {
                    System.out.println("Service file found: " + serviceFile);
                    try (BufferedReader reader = new BufferedReader(new InputStreamReader(serviceFile.openStream()))) {
                        String line;
                        while ((line = reader.readLine()) != null) {
                            line = line.trim();
                            if (!line.isEmpty() && !line.startsWith("#")) {
                                System.out.println("Service file content: " + line);
                                providerClasses.add(line);
                            }
                        }
                    }
                } else {
                    System.out.println("Service file not found: META-INF/services/org.desktop.remote.module.winder.GpadOsActionModule");
                }
            } catch (Exception e) {
                System.err.println("Error reading service file: " + e.getMessage());
                e.printStackTrace();
            }

            // Manually load providers
            List<GpadOsActionModule> providers = new ArrayList<>();
            for (String providerClass : providerClasses) {
                try {
                    Class<?> clazz = pluginClassLoader.loadClass(providerClass);
                    System.out.println("Manually loaded provider class: " + clazz.getName());
                    System.out.println("Provider module: " + clazz.getModule().getName());
                    if (GpadOsActionModule.class.isAssignableFrom(clazz)) {
                        GpadOsActionModule instance = (GpadOsActionModule) clazz.getDeclaredConstructor().newInstance();
                        System.out.println("Manually instantiated provider: " + instance.getName());
                        providers.add(instance);
                    } else {
                        System.out.println("Class " + clazz.getName() + " does not implement GpadOsActionModule");
                    }
                } catch (Exception e) {
                    System.err.println("Failed to load/instantiate provider " + providerClass + ": " + e.getMessage());
                    e.printStackTrace();
                }
            }
            System.out.println("Manually loaded providers: " + providers.size());

            // Try ServiceLoader
            ServiceLoader<GpadOsActionModule> loader;
            try {
                loader = ServiceLoader.load(GpadOsActionModule.class, pluginClassLoader);
            } catch (Exception e) {
                System.err.println("Failed to initialize ServiceLoader: " + e.getMessage());
                e.printStackTrace();
                return;
            }

            // Iterate providers
            try {
                loader.forEach(module -> System.out.println("Loaded: " + module.getName()));
            } catch (ServiceConfigurationError e) {
                System.err.println("ServiceLoader iteration error: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (Exception e) {
            System.err.println("Unexpected error in TestServiceLoader: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static ClassLoader loadPlugins() {
        try {
            File pluginsDir = new File("plugins");
            System.out.println("Plugins dir: " + pluginsDir.getAbsolutePath() + ", exists: " + pluginsDir.exists() +
                    ", isDirectory: " + pluginsDir.isDirectory() + ", canRead: " + pluginsDir.canRead());

            if (!pluginsDir.exists() || !pluginsDir.isDirectory() || !pluginsDir.canRead()) {
                System.out.println("Returning default classloader due to invalid plugins dir");
                return GpadOsActionModule.class.getClassLoader();
            }

            File[] jarFiles = pluginsDir.listFiles((dir, name) -> name.endsWith(".jar"));
            List<URL> urls = new ArrayList<>();
            if (jarFiles != null) {
                for (File jar : jarFiles) {
                    try {
                        urls.add(jar.toURI().toURL());
                        System.out.println("Added JAR: " + jar.getAbsolutePath());
                    } catch (MalformedURLException e) {
                        System.err.println("Invalid JAR URL: " + jar.getAbsolutePath() + " - " + e.getMessage());
                    }
                }
            }
            System.out.println("URLs added to classloader: " + urls.size());
            return new URLClassLoader(urls.toArray(new URL[0]), GpadOsActionModule.class.getClassLoader());
        } catch (Exception e) {
            System.err.println("Error in loadPlugins: " + e.getMessage());
            e.printStackTrace();
            return GpadOsActionModule.class.getClassLoader();
        }
    }
}