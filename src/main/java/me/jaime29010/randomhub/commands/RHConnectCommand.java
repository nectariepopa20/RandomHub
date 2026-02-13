package me.jaime29010.randomhub.commands;

import me.jaime29010.randomhub.RHPlugin;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Command;

public class RHConnectCommand extends Command {
    RHPlugin plugin;

    public RHConnectCommand(RHPlugin plugin) {
        super(plugin.getConfigGetter().getCommand(), plugin.getConfigGetter().getPermission(), plugin.getConfigGetter().getCommandAliases());
        this.plugin = plugin;
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        if (!(sender instanceof ProxiedPlayer)) {
            sender.sendMessage(new ComponentBuilder("This command can only be run by a player, you are a console.").color(ChatColor.RED).create());
            return;
        }
        ProxiedPlayer player = (ProxiedPlayer) sender;
        if (player.getServer() == null) {
            // Player not yet connected to any server (e.g. still connecting) - send to random hub
            ServerInfo target = plugin.getRandomServer();
            if (target != null && plugin.getServersList().contains(target.getName())) {
                String msg = ChatColor.translateAlternateColorCodes('&',
                    plugin.getConfigGetter().getCommandMessage().replaceAll("%servername%", target.getName()));
                sender.sendMessage(new ComponentBuilder(msg).create());
                player.connect(target);
            } else {
                sender.sendMessage(new ComponentBuilder(ChatColor.translateAlternateColorCodes('&', plugin.getConfigGetter().getCantConnectMessage())).create());
            }
            return;
        }
        String currentServer = player.getServer().getInfo().getName();
        if (!plugin.getServersList().contains(currentServer)) {
            ServerInfo target = plugin.getRandomServer();
            if (target == null) {
                sender.sendMessage(new ComponentBuilder(ChatColor.translateAlternateColorCodes('&', plugin.getConfigGetter().getCantConnectMessage())).create());
                return;
            }
            String msg = ChatColor.translateAlternateColorCodes('&',
                plugin.getConfigGetter().getCommandMessage().replaceAll("%servername%", target.getName()));
            sender.sendMessage(new ComponentBuilder(msg).create());
            player.connect(target);
        } else {
            sender.sendMessage(new ComponentBuilder(ChatColor.translateAlternateColorCodes('&', plugin.getConfigGetter().getAlreadyConnectedMessage())).create());
        }
    }
}