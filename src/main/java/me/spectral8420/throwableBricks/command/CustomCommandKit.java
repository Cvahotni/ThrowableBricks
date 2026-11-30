package me.spectral8420.throwableBricks.command;

import me.spectral8420.throwableBricks.ThrowableBricks;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class CustomCommandKit implements CommandExecutor {
    private final ThrowableBricks plugin;

    public CustomCommandKit(ThrowableBricks plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        CustomCommand customCommand = CustomCommandManager.getCommand(command.getName());

        if(customCommand == null) {
            return false;
        }

        customCommand.onCommand(plugin, commandSender, s, strings);
        return false;
    }
}
