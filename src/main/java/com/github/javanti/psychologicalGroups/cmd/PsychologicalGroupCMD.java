package com.github.javanti.psychologicalGroups.cmd;

import com.github.javanti.psychologicalGroups.PsychologicalGroups;
import com.github.javanti.psychologicalGroups.registry.PlayerRoleRegistry;
import java.util.List;

import com.github.javanti.psychologicalGroups.role.PlayerRole;
import lombok.NonNull;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PsychologicalGroupCMD extends AbstractCommand {
  private final PsychologicalGroups plugin;
  
  private final PlayerRoleRegistry roleRegistry;
  
  public PsychologicalGroupCMD(@NonNull String command, @NotNull PsychologicalGroups plugin, @NotNull PlayerRoleRegistry roleRegistry) {
    super(command, plugin);
      this.plugin = plugin;
    this.roleRegistry = roleRegistry;
  }
  
  public void execute(CommandSender sender, String label, String[] args) {
    if (args.length == 3 && args[0].equalsIgnoreCase("give")) {
      Player player = Bukkit.getPlayer(args[2]);
      if (player == null) {
        sender.sendMessage(ChatColor.RED + "игрок не в сети");
        return;
      } 
      if (!this.roleRegistry.giveRole(args[1],player.getUniqueId())) {
        sender.sendMessage(ChatColor.RED + "роли с таким id как "+args[1]+" не существует");
        return;
      }
      sender.sendMessage(ChatColor.GREEN + "роль "+args[1]+" успешно дана");
      return;
    } 
    if (args.length == 2 && args[0].equalsIgnoreCase("remove")) {
      Player player = Bukkit.getPlayer(args[1]);
      if (player == null) {
        sender.sendMessage(ChatColor.RED + "игрок не в сети");
        return;
      } 
      if(!this.roleRegistry.removeRole(player.getUniqueId())){
        sender.sendMessage(ChatColor.RED+" игрок не имел никакой роли");
        return;
      }
      sender.sendMessage(ChatColor.GREEN + "роль успешно удалена у игрока "+player.getName());
      return;
    } 
    if (args.length == 1) {
      if (args[0].equalsIgnoreCase("reload")) {
        this.plugin.reloadPlugin();
        sender.sendMessage(ChatColor.GREEN + "конфиг успешно перезагрузился");
        return;
      } 
      if (args[0].equalsIgnoreCase("help")) {
        sender.sendMessage(ChatColor.YELLOW + "=== Psychological Groups Commands ===");
        sender.sendMessage(ChatColor.AQUA + "/" + ChatColor.AQUA + " give <role> <player> - назначить роль игроку");
        sender.sendMessage(ChatColor.AQUA + "/" + ChatColor.AQUA + " remove <player> - удаляет роль у игрока");
        sender.sendMessage(ChatColor.AQUA + "/" + ChatColor.AQUA + " reload - перезагружает конфиги");
        sender.sendMessage(ChatColor.AQUA + "/" + ChatColor.AQUA + " help - выводит данный список");
        sender.sendMessage(ChatColor.AQUA + "/" + ChatColor.AQUA + " info <player> - выводит информацию о роли игрока");
        return;
      } 
    }
    if(args[0].equalsIgnoreCase("info") && args.length == 2){
      Player player = Bukkit.getPlayer(args[1]);
      if(player == null) {
        sender.sendMessage(ChatColor.RED + "игрок не в сети");
        return;
      }
      PlayerRole role = this.roleRegistry.getRole(player.getUniqueId());
      if(role == null) {
        sender.sendMessage(ChatColor.RED + "игрок не имел никакой роли");
        return;
      }
      sender.sendMessage(ChatColor.GREEN + "роль: "+role.getRoleName());
      return;

    }
    sender.sendMessage(ChatColor.RED + "некорректная команда. Используйте"+ ChatColor.RED + "/" + ChatColor.YELLOW + "/pGroups help");
  }
  
  @Nullable
  public List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
    if (strings.length == 1)
      return List.of("give", "remove", "reload", "help","info");
    if (strings.length == 2 && strings[0].equalsIgnoreCase("give"))
      return this.roleRegistry.getRoles().keySet().stream().toList();
    if (strings.length == 3 && strings[0].equalsIgnoreCase("give"))
      return null;
    if (strings.length == 2 && strings[0].equalsIgnoreCase("remove"))
      return null;
    if (strings.length == 3 && strings[0].equalsIgnoreCase("info"))
      return null;
    return List.of();
  }
}