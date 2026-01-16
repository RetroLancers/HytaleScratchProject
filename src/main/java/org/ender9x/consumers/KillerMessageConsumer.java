package org.ender9x.consumers;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.modules.entity.damage.Damage;
import com.hypixel.hytale.server.core.modules.entity.damage.event.KillFeedEvent;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.ender9x.registries.FriendRegistry;

import java.util.function.Consumer;


public class KillerMessageConsumer<T extends KillFeedEvent.KillerMessage>
        implements Consumer<T> {

    private final FriendRegistry friendRegistry;

    public KillerMessageConsumer(FriendRegistry friendRegistry) {
        this.friendRegistry = friendRegistry;
    }

    @Override
    public void accept(T event) {
        Damage damage = event.getDamage();
        Ref<EntityStore> targetRef = event.getTargetRef();


        event.setMessage(Message.raw("You eliminated your target!"));
    }
}