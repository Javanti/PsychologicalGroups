package com.github.javanti.psychologicalGroups;

import com.github.javanti.psychologicalGroups.cmd.PsychologicalGroupCMD;
import com.github.javanti.psychologicalGroups.config.DefaultConfig;
import com.github.javanti.psychologicalGroups.handler.impl.*;
import com.github.javanti.psychologicalGroups.handler.impl.elf.ElfInBedHandler;
import com.github.javanti.psychologicalGroups.handler.impl.elf.ElfPotionResistanceHandler;
import com.github.javanti.psychologicalGroups.handler.impl.schizophrenic.SchizophrenicInteractingHandler;
import com.github.javanti.psychologicalGroups.handler.impl.sociophobic.SociohobicAttackingHandler;
import com.github.javanti.psychologicalGroups.handler.impl.sociophobic.SociohobicBlockPlaceHandler;
import com.github.javanti.psychologicalGroups.handler.impl.sociophobic.SociophobicInBedHandler;
import com.github.javanti.psychologicalGroups.handler.impl.vampire.VampirePotionResistanceEffectImmunityHandler;

import com.github.javanti.psychologicalGroups.listener.PluginListener;
import com.github.javanti.psychologicalGroups.registry.PlayerRoleHandlerRegistry;
import com.github.javanti.psychologicalGroups.registry.PlayerRoleRegistry;
import com.github.javanti.psychologicalGroups.role.ConfigurablePlayerRole;
import com.github.javanti.psychologicalGroups.role.PlayerRole;
import com.github.javanti.psychologicalGroups.role.impl.*;
import com.github.javanti.psychologicalGroups.task.*;
import lombok.NonNull;
import org.bukkit.Bukkit;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityPotionEffectEvent;
import org.bukkit.event.player.*;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitScheduler;

public final class PsychologicalGroups extends JavaPlugin {
    private DefaultConfig defaultConfig;
    private PlayerRoleRegistry playerRoleRegistry;

    private ScaredMonsterTask scaredMonsterTask;

    @Override
    public void onEnable() {
        defaultConfig = new DefaultConfig(this);
        playerRoleRegistry = new PlayerRoleRegistry();
        PlayerRoleHandlerRegistry handlerRegistry = new PlayerRoleHandlerRegistry(playerRoleRegistry);

        new PsychologicalGroupCMD("pGroups", this, playerRoleRegistry);
        Bukkit.getPluginManager().registerEvents(new PluginListener(handlerRegistry,this), this);

        registerRoles();
        registerRoleHandlers(handlerRegistry);
        registerTasks();
    }

    @Override
    public void onDisable() {

    }

    public void reloadPlugin() {
        defaultConfig.reloadConfig();
        playerRoleRegistry.clearAll();
        Bukkit.getScheduler().cancelTasks(this);
        this.scaredMonsterTask.run();
        registerTasks();

    }

    private void registerRoles() {
        playerRoleRegistry.registerRole(new VampireRole());
        playerRoleRegistry.registerRole(new SchizophrenicRole());
        playerRoleRegistry.registerRole(new SociophobicRole());
        playerRoleRegistry.registerRole(new IrradiatedRole());
        playerRoleRegistry.registerRole(new ElfRole());
        playerRoleRegistry.registerRole(new WerwolfRole(defaultConfig));
    }

    private void registerRoleHandlers(@NonNull PlayerRoleHandlerRegistry handlerRegistry) {

        handlerRegistry.registerHandler(new ElfPotionResistanceHandler(),EntityPotionEffectEvent.class,ElfRole.class);
        handlerRegistry.registerHandler(new ElfInBedHandler(), PlayerBedEnterEvent.class, ElfRole.class);

        handlerRegistry.registerHandler(new SociophobicInBedHandler(defaultConfig), PlayerBedEnterEvent.class, SociophobicRole.class);
        handlerRegistry.registerHandler(new SociohobicBlockPlaceHandler(), BlockPlaceEvent.class, SociophobicRole.class);
        handlerRegistry.registerHandler(new SociohobicAttackingHandler(), EntityDamageByEntityEvent.class, SociophobicRole.class);

        handlerRegistry.registerHandler(new SchizophrenicInteractingHandler(), PlayerInteractEvent.class, SchizophrenicRole.class);

        handlerRegistry.registerHandler(new VampirePotionResistanceEffectImmunityHandler(), EntityPotionEffectEvent.class, VampireRole.class);

        handlerRegistry.registerForAll(new ForeverRoleEffectsAfterMilkHandler<>(),PlayerItemConsumeEvent.class,ConfigurablePlayerRole.class);
        handlerRegistry.registerForAll(new ForeverRoleEffectsAfterRespawnHandler<>(), PlayerRespawnEvent.class, ConfigurablePlayerRole.class);
        handlerRegistry.registerForAll(new FoodFilterHandler<>(),PlayerItemConsumeEvent.class,ConfigurablePlayerRole.class);
        handlerRegistry.registerForAll(new PlayerJoinGameHandler<>(), PlayerJoinEvent.class, PlayerRole.class);
        handlerRegistry.registerForAll(new PlayerLeaveGameHandler<>(), PlayerQuitEvent.class,PlayerRole.class);





        handlerRegistry.registerHandler(new PlayerCantSleepingHandler<>(), PlayerBedEnterEvent.class,VampireRole.class);
        handlerRegistry.registerHandler(new PlayerCantSleepingHandler<>(), PlayerBedEnterEvent.class,SchizophrenicRole.class);
        handlerRegistry.registerHandler(new PlayerCantSleepingHandler<>(),PlayerBedEnterEvent.class,WerwolfRole.class);

    }

    private void registerTasks() {
        BukkitScheduler scheduler = Bukkit.getScheduler();
        scheduler.runTaskTimer(this, new BoostEffectsTask(playerRoleRegistry), defaultConfig.getBoostEffectsTicks(), defaultConfig.getBoostEffectsTicks());
        scheduler.runTaskTimer(this, new BurningInSonTask(playerRoleRegistry, defaultConfig.getBurnInSunTicks()), 0L, defaultConfig.getBurnInSunTicks());
        scheduler.runTaskTimer(this, new IsNightTask(playerRoleRegistry), 0L, defaultConfig.getFlyingTicks());
        this.scaredMonsterTask = new ScaredMonsterTask();
        scheduler.runTaskTimer(this, this.scaredMonsterTask, 0L, defaultConfig.getPlayersNerdyTicks());
        scheduler.runTaskTimer(this, new PlayersNerdyTask(playerRoleRegistry, this.scaredMonsterTask, defaultConfig), 0L, defaultConfig.getPlayersNerdyTicks());
        scheduler.runTaskTimer(this, new RandomNegativeEffectsTask(playerRoleRegistry), defaultConfig.getRandomNegativeEffectsTicks(), defaultConfig.getRandomNegativeEffectsTicks());
    }
}
