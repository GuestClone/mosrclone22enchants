package rclone22.modsrc22.mosrclone22enchants.api.customevents;

import net.minecraft.entity.Entity;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

@Cancelable
public class EntityUpdateEvent extends EntityEvent {

    public EntityUpdateEvent(Entity entity) {
        super(entity);
    }

}