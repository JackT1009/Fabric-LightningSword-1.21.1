package Jack.LightningSword.item;

import Jack.LightningSword.LightningSword;
import Jack.LightningSword.LightningSwordDataGenerator;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;

public class LightningSwordItem extends SwordItem {
    // The Constructor: This is called when the item is created
    public LightningSwordItem(ToolMaterial toolMaterial, Settings settings) {
        super(toolMaterial, settings);
    }
    @Override
    public boolean postHit(ItemStack stack, LivingEntity entity, LivingEntity attacker) {
        int ActiveKills = stack.getOrDefault(LightningSword.KILL_COUNT, 0);
        if (ActiveKills >= 10) {
            LightningEntity lightning = EntityType.LIGHTNING_BOLT.create(entity.getWorld());
            if (lightning != null) {
                entity.damage(entity.getDamageSources().lightningBolt(), 20.0f);
                lightning.refreshPositionAfterTeleport(entity.getPos());
                entity.getWorld().spawnEntity(lightning);
            }
            ActiveKills = 0;
            stack.set(LightningSword.KILL_COUNT, ActiveKills);

        }
        else {
            stack.set(LightningSword.KILL_COUNT, ActiveKills);
        }
        return super.postHit(stack, entity, attacker);
    }
}