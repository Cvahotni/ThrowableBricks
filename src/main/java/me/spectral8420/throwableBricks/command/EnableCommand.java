package me.spectral8420.throwableBricks.command;

import me.spectral8420.throwableBricks.GlobalState;
import me.spectral8420.throwableBricks.ThrowableBricks;
import org.bukkit.command.CommandSender;

public class EnableCommand extends CustomCommand{
    @Override
    public String getName() {
        return "brickenable";
    }

    @Override
    public void onCommand(ThrowableBricks plugin, CommandSender sender, String label, String[] args) {
        //TODO: Add in a lang.yml file, for custom message support later on.

        sender.sendMessage("ThrowableBricks has been enabled for use in-game.");
        GlobalState.setIsEnabled(true);
    }
}
