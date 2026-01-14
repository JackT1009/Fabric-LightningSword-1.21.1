package Jack.LightningSword;

import Jack.LightningSword.item.ModItems;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.item.ModelPredicateProviderRegistry;
import net.minecraft.util.Identifier;

public class LightningSwordClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelPredicateProviderRegistry.register(ModItems.LIGHTNING_SWORD, Identifier.of(LightningSword.MOD_ID, "charged"),
                (stack, world, entity, seed) -> {
                    return stack.getOrDefault(LightningSword.KILL_COUNT, 0) >= 10 ? 1.0f : 0.0f;
                });
    }
}
