package core;

import contract.IQuestionPlugin;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class PluginManager {
    private final String pluginDir;

    public PluginManager(String pluginDir) {
        this.pluginDir = pluginDir;
    }

    public List<IQuestionPlugin> loadPlugins() {
        List<IQuestionPlugin> plugins = new ArrayList<>();
        File dir = new File(pluginDir);

        if (!dir.exists() || !dir.isDirectory()) {
            System.out.println("Plugin directory not found: " + dir.getAbsolutePath());
            return plugins;
        }

        File[] files = dir.listFiles((d, name) -> name.endsWith(".jar"));
        if (files == null) return plugins;

        for (File file : files) {
            try {
                plugins.addAll(loadPluginsFromJar(file));
            } catch (Exception e) {
                System.err.println("Failed to load plugin from " + file.getName() + ": " + e.getMessage());
            }
        }
        return plugins;
    }

    private List<IQuestionPlugin> loadPluginsFromJar(File jarFile) throws IOException, ClassNotFoundException {
        List<IQuestionPlugin> plugins = new ArrayList<>();
        URL[] urls = { jarFile.toURI().toURL() };
        
        // We use a new ClassLoader for each scan or a shared one?
        // For simplicity in this PoC, we create a new ClassLoader for each JAR to ensure isolation 
        // and avoid conflicts, though a shared one is also possible.
        // Ideally, we should close this, but URLClassLoader.close() is Java 7+.
        URLClassLoader loader = new URLClassLoader(urls, this.getClass().getClassLoader());

        try (JarFile jar = new JarFile(jarFile)) {
            Enumeration<JarEntry> entries = jar.entries();
            while (entries.hasMoreElements()) {
                JarEntry entry = entries.nextElement();
                if (entry.isDirectory() || !entry.getName().endsWith(".class")) {
                    continue;
                }

                String className = entry.getName().substring(0, entry.getName().length() - 6).replace('/', '.');
                try {
                    Class<?> cls = loader.loadClass(className);
                    if (IQuestionPlugin.class.isAssignableFrom(cls) && !cls.isInterface()) {
                        plugins.add((IQuestionPlugin) cls.getDeclaredConstructor().newInstance());
                        System.out.println("Loaded plugin: " + className);
                    }
                } catch (Throwable e) {
                    // Ignore classes that cannot be loaded or instantiated (e.g. helper classes)
                }
            }
        }
        return plugins;
    }
}
