import org.bukkit.command.CommandExecutor;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class CommandHandler {

    private final JavaPlugin plugin;

    public CommandHandler(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void registerAll() {
        try {
            String jarPath = URLDecoder.decode(
                plugin.getClass().getProtectionDomain().getCodeSource().getLocation().getPath(),
                StandardCharsets.UTF_8
            );

            try (JarFile jar = new JarFile(jarPath)) {
                Enumeration<JarEntry> entries = jar.entries();

                while (entries.hasMoreElements()) {
                    JarEntry entry = entries.nextElement();
                    String name = entry.getName();

                    if (name.startsWith("commands/") && name.endsWith(".class") && !name.contains("$")) {
                        String className = name.replace("/", ".").replace(".class", "");
                        Class<?> clazz = Class.forName(className);

                        if (CommandExecutor.class.isAssignableFrom(clazz)) {
                            String simpleName = clazz.getSimpleName();
                            String cmdName = simpleName.replace("Command", "").toLowerCase();

                            PluginCommand pluginCmd = plugin.getCommand(cmdName);
                            if (pluginCmd != null) {
                                CommandExecutor executor = (CommandExecutor) clazz.getDeclaredConstructor().newInstance();
                                pluginCmd.setExecutor(executor);
                                plugin.getLogger().info("Auto-registered /" + cmdName);
                            } else {
                                plugin.getLogger().warning("Found " + simpleName + " but /" + cmdName + " is missing from plugin.yml!");
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            plugin.getLogger().severe("Failed to auto-register commands!");
            e.printStackTrace();
        }
    }
}
