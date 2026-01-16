package org.ender9x.helpers;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.math.vector.Vector3f;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.npc.NPCPlugin;
import com.hypixel.hytale.server.npc.entities.NPCEntity;
import it.unimi.dsi.fastutil.Pair;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class NpcSpawnHelper {

    public Pair<Ref<EntityStore>, NPCEntity> spawnNPC(
            @NonNullDecl PlayerRef playerRef,
            Store<EntityStore> store,
            String roleName,
            Vector3d position,
            Vector3f rotation
    ) {
        NPCPlugin npcPlugin = NPCPlugin.get();
        int roleIndex = npcPlugin.getIndex(roleName);

        playerRef.sendMessage(Message.raw("Role Index: %d".formatted(roleIndex)));
        return npcPlugin.spawnEntity(
                store,
                roleIndex,
                position,
                rotation,
                null,
                null   // No post-spawn callback
        );
    }

    public Pair<Ref<EntityStore>, NPCEntity> spawnNPCWithCallback(
            @NonNullDecl PlayerRef playerRef,
            Store<EntityStore> store,
            String roleName,
            Vector3d position,
            Vector3f rotation
    ) {
        NPCPlugin npcPlugin = NPCPlugin.get();
        int roleIndex = npcPlugin.getIndex(roleName);
        playerRef.sendMessage(Message.raw("Role Index: %d".formatted(roleIndex)));
        return npcPlugin.spawnEntity(
                store,
                roleIndex,
                position,
                rotation,
                null,
                (npc, ref, componentStore) -> {

                    playerRef.sendMessage(Message.raw("Spawned npc: %s".formatted(npc.getNPCTypeId())));
                    npc.getRole().getStateSupport().setState(ref, "Idle", null, componentStore);
                }
        );
    }
}
