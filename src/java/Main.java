import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;


public class Main extends JavaPlugin {

    private DataManager data;

    @Override
    public void onEnable() {
        getLogger().info("Xyver's utilities (for v1.21.4) is enabled!");

        new CommandHandler(this).registerAll();
        data = new DataManager(this);
    }

}
