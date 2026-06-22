package io.famellad.chileandelight.registry;

import com.axperty.delightlib.api.DelightApi;
import com.axperty.delightlib.api.FoodDuration;
import io.famellad.chileandelight.ChileanDelight;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Objects;

//import vectorwing.farmersdelight.common.tag.CommonTags;

public class FarmersInit {
    public static DelightApi addon;

    public FarmersInit(IEventBus bus) {
        addon = DelightApi.create(ChileanDelight.MOD_ID, bus)
                .withCreativeTab("Chilean Delight",
                            () -> new ItemStack(Objects.requireNonNull(ForgeRegistries.ITEMS.getValue(ResourceLocation.fromNamespaceAndPath("chileandelight", "sopaipilla")))
                        ));
                        //() -> new ItemStack(Items.BREAD));

        addon.food("pumpkin_dough")
                .nutrition(2)
                .saturation(0.3f)
                .withEffect(() -> MobEffects.HUNGER, 300, 0, 0.66f)
                .hideEffectTooltip()
                .build();

        addon.food("manjar")
                .nutrition(6)
                .saturation(0.15f)
                .bowlFood()
                .build();

        addon.food("mote")
                .nutrition(1)
                .saturation(0.5f)
                .fast()
                .alwaysEdible()
                .build();

        addon.food("sopaipilla")
                .nutrition(4)
                .saturation(1.0f)
                .build();

        addon.food("chicken_cazuela")
                .nutrition(12)
                .saturation(0.9f)
                .withNourishment(FoodDuration.MEDIUM)
                .bowlFood()
                .build();

        addon.food("beef_cazuela")
                .nutrition(12)
                .saturation(0.9f)
                .withNourishment(FoodDuration.MEDIUM)
                .bowlFood()
                .build();

        addon.food("potato_pie")
                .nutrition(14)
                .saturation(0.75f)
                .withNourishment(FoodDuration.MEDIUM)
                .bowlFood()
                .build();

        addon.food("huaso_roll")
                .nutrition(10)
                .saturation(0.8f)
                .withNourishment(FoodDuration.SHORT)
                .build();

        addon.food("raw_pino_empanada") // TODO model, texture
                .nutrition(4)
                .saturation(0.5f)
                .withEffect(() -> MobEffects.HUNGER, 300, 0, 0.4f)
                .hideEffectTooltip()
                .build();

        addon.food("pino_empanada") // TODO model, texture
                .nutrition(7)
                .saturation(0.8f)
                .build();

        addon.food("chilean_salad")
                .nutrition(5)
                .saturation(0.66f)
                .withEffect(() -> MobEffects.REGENERATION, 100, 0, 1.0f)
                .bowlFood()
                .build();

        addon.placeableFood("milhoja_cake") // TODO model, texture, lang, recipe
                .feast(addon.food("slice_of_milhoja") // TODO model, texture, lang
                        .nutrition(3)
                        .saturation(0.33f)
                        .withEffect(() -> MobEffects.MOVEMENT_SPEED, 600, 0, 1.0f))
                .build();
    }
}
