package com.cs2mod.items;

import com.cs2mod.CS2Mod;
import net.minecraft.item.Item;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item BUTTERFLY_KNIFE = new ButterflyKnifeItem(
            new Item.Settings()
                    .maxCount(1)
                    .attributeModifiers(SwordItem.createAttributeModifiers(ToolMaterials.DIAMOND, 3, -2.4f))
    );

    public static void register() {
        Registry.register(Registries.ITEM,
                Identifier.of(CS2Mod.MOD_ID, "butterfly_knife"),
                BUTTERFLY_KNIFE);
    }
}
