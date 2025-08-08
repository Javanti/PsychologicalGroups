package com.github.javanti.psychologicalGroups.cmd;


import javax.annotation.Nullable;
import lombok.NonNull;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;


public abstract class AbstractCommand implements CommandExecutor, TabCompleter {
    protected AbstractCommand(@NonNull String command, @NonNull JavaPlugin plugin) {
        PluginCommand pluginCommand = plugin.getCommand(command);
        if (pluginCommand != null) {
            pluginCommand.setExecutor(this);
            pluginCommand.setTabCompleter(this);
        }
    }

    public abstract void execute(CommandSender paramCommandSender, String paramString, String[] paramArrayOfString);

    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @Nullable String[] args) {
        execute(sender, label, args);
        return true;
    }
}