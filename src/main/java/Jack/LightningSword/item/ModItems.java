package Jack.LightningSword.item;

import Jack.LightningSword.LightningSword;
import net.minecraft.item.Item;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import javax.tools.Tool;

public class ModItems {

    // 1. This is a helper method. It's like a shortcut.
    // It takes a String (name) and an Item object.
    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(LightningSword.MOD_ID, name), item);
    }

    // 2. This is where we will actually "list" your sword.
    // We use your custom class "LightningSwordItem" instead of the basic "SwordItem"
    public static final Item LIGHTNING_SWORD = registerItem("lightning_sword",
            new LightningSwordItem(ToolMaterials.DIAMOND,
                    new Item.Settings().attributeModifiers(
                            SwordItem.createAttributeModifiers(ToolMaterials.DIAMOND, 3, -2.4f)
                    )
            )
    );

    // 3. This is the method we call from your Main file to "wake up" this class.
    public static void registerModItems() {
        LightningSword.LOGGER.info("Registering Mod Items for " + LightningSword.MOD_ID);
    }
}
