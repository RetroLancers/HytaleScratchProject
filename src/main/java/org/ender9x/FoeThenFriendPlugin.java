package org.ender9x;

import com.hypixel.hytale.component.*;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.BootEvent;
import com.hypixel.hytale.server.core.event.events.entity.EntityRemoveEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerChatEvent;
import com.hypixel.hytale.server.core.modules.entity.damage.Damage;
import com.hypixel.hytale.server.core.modules.entity.damage.event.KillFeedEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import org.ender9x.commands.PrintPluginInfoCommand;
import org.ender9x.commands.SpawnFrog;
import org.ender9x.commands.SpawnPlayerFriend;
import org.ender9x.registries.FriendRegistry;

import javax.annotation.Nonnull;

/**
 * This class serves as the entrypoint for your plugin. Use the setup method to register into game registries or add
 * event listeners.
 */
public class FoeThenFriendPlugin extends JavaPlugin {

    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

    public FoeThenFriendPlugin(@Nonnull JavaPluginInit init) {
        super(init);
        LOGGER.atInfo().log("Hello from " + this.getName() + " version " + this.getManifest().getVersion().toString());
    }

    private void onBoot(BootEvent event) {

    }

    @Override
    protected void setup() {
        getEventRegistry().register(BootEvent.class, this::onBoot);
        LOGGER.atInfo().log("Setting up plugin " + this.getName());
        this.getCommandRegistry().registerCommand(new SpawnPlayerFriend());
        this.getCommandRegistry().registerCommand(new SpawnFrog());
        this.getCommandRegistry().registerCommand(new PrintPluginInfoCommand(this.getName(), this.getManifest().getVersion().toString()));
        var friendRegistry = new FriendRegistry();
        var eventBus = getEventRegistry();

        eventBus.registerGlobal(EntityRemoveEvent.class,  this::entityRemoved);


    }

    private void entityRemoved(EntityRemoveEvent entityRemoveEvent) {
        LOGGER.atInfo().log("Hello from " + this.getName() + " version " + this.getManifest().getVersion().toString());
    }




}

