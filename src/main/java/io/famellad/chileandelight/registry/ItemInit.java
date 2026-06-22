package io.famellad.chileandelight.registry;

import io.famellad.chileandelight.ChileanDelight;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ItemInit {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, ChileanDelight.MOD_ID);

//    public static final RegistryObject<Item> PUMPKIN_DOUGH = ITEMS.register("pumpkin_dough",
//            () -> new Item(new Item.Properties()));
}
