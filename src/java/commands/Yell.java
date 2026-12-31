package commands;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;

public class Yell implements CommandExecutor, TabCompleter {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length < 2) {
            sender.sendMessage(Component.text("§x§5§4§D§A§F§4X§x§5§4§C§C§E§Dy§x§5§4§B§E§E§6v§x§5§4§B§1§D§Fe§x§5§4§A§3§D§8r§x§5§4§9§5§D§2U§x§5§4§8§7§C§Bt§x§5§4§7§A§C§4i§x§5§4§6§C§B§Dl§x§5§4§5§E§B§6s §r| Usage: /" + label + " <player|self|all> <message>", NamedTextColor.RED));
            return true;
        }

        String targetArg = args[0];
        String message = String.join(" ", Arrays.copyOfRange(args, 1, args.length));

        Title title = Title.title(
            Component.text(message, NamedTextColor.GOLD),
            Component.text("From: " + sender.getName(), NamedTextColor.GRAY)
        );

        if (targetArg.equalsIgnoreCase("all")) {
            // Permission check for "all"
            if (!sender.hasPermission("XyverUtils.yell.all")) {
                sender.sendMessage(Component.text("§x§5§4§D§A§F§4X§x§5§4§C§C§E§Dy§x§5§4§B§E§E§6v§x§5§4§B§1§D§Fe§x§5§4§A§3§D§8r§x§5§4§9§5§D§2U§x§5§4§8§7§C§Bt§x§5§4§7§A§C§4i§x§5§4§6§C§B§Dl§x§5§4§5§E§B§6s §r| Only admins can send titles to everyone!", NamedTextColor.RED));
                return true;
            }
            Bukkit.getServer().showTitle(title);
            sender.sendMessage(Component.text("§x§5§4§D§A§F§4X§x§5§4§C§C§E§Dy§x§5§4§B§E§E§6v§x§5§4§B§1§D§Fe§x§5§4§A§3§D§8r§x§5§4§9§5§D§2U§x§5§4§8§7§C§Bt§x§5§4§7§A§C§4i§x§5§4§6§C§B§Dl§x§5§4§5§E§B§6s §r| Sent title to everyone!", NamedTextColor.GREEN));
        } else if (targetArg.equalsIgnoreCase("self")) {
            if (sender instanceof Player player) {
                player.showTitle(title);
            } else {
                sender.sendMessage(Component.text("§x§5§4§D§A§F§4X§x§5§4§C§C§E§Dy§x§5§4§B§E§E§6v§x§5§4§B§1§D§Fe§x§5§4§A§3§D§8r§x§5§4§9§5§D§2U§x§5§4§8§7§C§Bt§x§5§4§7§A§C§4i§x§5§4§6§C§B§Dl§x§5§4§5§E§B§6s §r| Console can't use 'self'!", NamedTextColor.RED));
            }
        } else {
            Player target = Bukkit.getPlayerExact(targetArg);
            if (target != null) {
                target.showTitle(title);
                sender.sendMessage(Component.text("§x§5§4§D§A§F§4X§x§5§4§C§C§E§Dy§x§5§4§B§E§E§6v§x§5§4§B§1§D§Fe§x§5§4§A§3§D§8r§x§5§4§9§5§D§2U§x§5§4§8§7§C§Bt§x§5§4§7§A§C§4i§x§5§4§6§C§B§Dl§x§5§4§5§E§B§6s §r| Sent title to " + target.getName() + "!", NamedTextColor.GREEN));
            } else {
                sender.sendMessage(Component.text("§x§5§4§D§A§F§4X§x§5§4§C§C§E§Dy§x§5§4§B§E§E§6v§x§5§4§B§1§D§Fe§x§5§4§A§3§D§8r§x§5§4§9§5§D§2U§x§5§4§8§7§C§Bt§x§5§4§7§A§C§4i§x§5§4§6§C§B§Dl§x§5§4§5§E§B§6s §r| Player '" + targetArg + "' is not online!", NamedTextColor.RED));
            }
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            List<String> suggestions = new ArrayList<>();
            
            // Only suggest "all" if the sender has the permission node
            if (sender.hasPermission("XyverUtils.yell.all")) {
                suggestions.add("all");
            }
            suggestions.add("self");

            for (Player p : Bukkit.getOnlinePlayers()) {
                suggestions.add(p.getName());
            }

            return suggestions.stream()
                .filter(s -> s.toLowerCase().startsWith(args[0].toLowerCase()))
                .toList();
        }

        if (args.length == 2) {
            return List.of("<message>");
        }

        return List.of();
    }
}
