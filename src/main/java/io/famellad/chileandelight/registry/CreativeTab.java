package io.famellad.chileandelight.registry;

import io.famellad.chileandelight.ChileanDelight;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

@Mod.EventBusSubscriber(modid = ChileanDelight.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CreativeTab {
    public static void addContent(BuildCreativeModeTabContentsEvent event) {
        //System.out.println("ADDING ITEMS TO CREATIVE TAB");

        if (event.getTabKey().location().toString().equals("chileandelight:tab")) {
//            var pumpkinDough = ForgeRegistries.ITEMS.getValue(ResourceLocation.tryParse("chileandelight:pumpkin_dough"));
//
//            if (pumpkinDough != null)
//                event.accept(pumpkinDough);
        }
    }
}
