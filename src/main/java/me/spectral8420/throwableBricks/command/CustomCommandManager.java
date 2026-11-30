package me.spectral8420.throwableBricks.command;

import me.spectral8420.throwableBricks.ThrowableBricks;
import me.spectral8420.throwableBricks.helper.ConsoleHelper;
import org.bukkit.ChatColor;
import org.bukkit.command.PluginCommand;

import java.util.ArrayList;
import java.util.List;

public class CustomCommandManager {
    private static final List<CustomCommand> commands = new ArrayList<>();

    public static void registerAllCommands(ThrowableBricks plugin) {
        registerCommand(plugin, new EnableCommand());
        registerCommand(plugin, new DisableCommand());
    }

    public static void registerCommand(ThrowableBricks plugin, CustomCommand command) {
        commands.add(command);
        PluginCommand pluginCommand = plugin.getCommand(command.getName());

        if(pluginCommand == null) {
            ConsoleHelper.sendMessage(ChatColor.RED + "Failed to register command: " + command.getName());
            return;
        }

        pluginCommand.setExecutor(new CustomCommandKit(plugin));
    }

    public static CustomCommand getCommand(String name) {
        for(CustomCommand command : commands) {
            if(command.getName().equalsIgnoreCase(name)) {
                return command;
            }
        }

        return null;
    }
}
