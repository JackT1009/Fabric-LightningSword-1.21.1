package Jack.LightningSword;

import Jack.LightningSword.item.LightningSwordItem;
import Jack.LightningSword.item.ModItems;
import com.mojang.serialization.Codec;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.component.ComponentType;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LightningSword implements ModInitializer {
	public static final String MOD_ID = "lightningsword";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static final ComponentType<Integer> KILL_COUNT = ComponentType.<Integer>builder()
			.codec(Codec.INT) // Tells Java this is a whole number
			.packetCodec(PacketCodecs.VAR_INT) // Tells Java how to send this over the internet
			.build();

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		Registry.register(Registries.DATA_COMPONENT_TYPE, Identifier.of(MOD_ID, "kill_count"), KILL_COUNT);{
		}
		ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
			if (damageSource.getAttacker() instanceof PlayerEntity player) {
				ItemStack stack = player.getMainHandStack();

				if (stack.getItem() instanceof LightningSwordItem) {
					int ActiveKills = stack.getOrDefault(KILL_COUNT, 0);
					ActiveKills++;
					if (ActiveKills > 10) {
						ActiveKills = 10;
						stack.set(KILL_COUNT, ActiveKills);
					}
					else {
						stack.set(KILL_COUNT, ActiveKills);
					}
				} // This closes the Sword check
			} // This closes the Player check
		}); // This closes the Alarm (Note: it needs }); to close the parenthesis!)
	} // This closes onInitialize
} // This closes the Class