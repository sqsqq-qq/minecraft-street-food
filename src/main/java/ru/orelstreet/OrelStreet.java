package ru.orelstreet;

import java.util.List;
import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod("orelstreet")
public final class OrelStreet {
    static final String ID="orelstreet";
    static final DeferredRegister.Items ITEMS=DeferredRegister.createItems(ID);
    static final java.util.function.Supplier<Item> DANISH=ITEMS.registerSimpleItem("danish",meal(9));
    static final java.util.function.Supplier<Item> FRENCH=ITEMS.registerSimpleItem("french",meal(8));
    private static Item.Properties meal(int points) {
        return new Item.Properties().stacksTo(16).food(new FoodProperties.Builder()
            .nutrition(points).saturationModifier(0.65f).build());
    }

    public OrelStreet(IEventBus bus) {
        var blocks=DeferredRegister.createBlocks(ID);
        var counter=ITEMS.registerSimpleBlockItem(blocks.register("wurster",Counter::new));
        blocks.register(bus);
        var materials=DeferredRegister.create(Registries.ARMOR_MATERIAL,ID);
        var fabric=materials.register("workwear",()->new ArmorMaterial(
            Map.of(ArmorItem.Type.CHESTPLATE,3),12,SoundEvents.ARMOR_EQUIP_LEATHER,
            ()->Ingredient.of(Items.BLUE_WOOL),
            List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(ID,"ozon_job"))),0,0));
        var jacket=ITEMS.register("ozon_job",()->new ArmorItem(fabric,ArmorItem.Type.CHESTPLATE,
            new Item.Properties().durability(120)));
        materials.register(bus);
        ITEMS.register(bus);
        bus.addListener((BuildCreativeModeTabContentsEvent event)->{
            if(event.getTabKey()==CreativeModeTabs.FOOD_AND_DRINKS) {
                event.accept(DANISH.get());
                event.accept(FRENCH.get());
            }
            if(event.getTabKey()==CreativeModeTabs.COMBAT) event.accept(jacket.get());
            if(event.getTabKey()==CreativeModeTabs.FUNCTIONAL_BLOCKS) event.accept(counter.get());
        });
    }
}
