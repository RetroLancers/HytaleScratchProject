package org.ender9x.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.math.vector.Vector3f;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.ender9x.helpers.NpcSpawnHelper;

public class SpawnPlayerFriend extends AbstractPlayerCommand {
    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();
    public SpawnPlayerFriend() {

        super("friend", "some command");
        setPermissionGroups("Adventure", "Creative");
    }




    @Override
    protected void execute(@NonNullDecl CommandContext commandContext, @NonNullDecl Store<EntityStore> store, @NonNullDecl Ref<EntityStore> ref, @NonNullDecl PlayerRef playerRef, @NonNullDecl World world) {
        NpcSpawnHelper spawnHelper = new NpcSpawnHelper();
        Vector3d position = playerRef.getTransform().getPosition();
        Vector3f rotation = playerRef.getTransform().getRotation();
        spawnHelper.spawnNPC(playerRef,store,"Horse", position,rotation);
        playerRef.sendMessage(Message.raw("Done!"));
    }
}
