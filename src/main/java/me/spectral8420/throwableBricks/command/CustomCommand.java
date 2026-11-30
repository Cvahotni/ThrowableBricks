package me.spectral8420.throwableBricks.command;

import me.spectral8420.throwableBricks.ThrowableBricks;
import org.bukkit.command.CommandSender;

public abstract class CustomCommand {
    public abstract String getName();
    public abstract void onCommand(ThrowableBricks plugin, CommandSender sender, String label, String[] args);
}
