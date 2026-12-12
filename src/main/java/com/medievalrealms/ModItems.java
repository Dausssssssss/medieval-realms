package com.medievalrealms;

import java.util.function.Function;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public class ModItems {
	public static final Item STEEL_INGOT = register(
			"steel_ingot", Item::new, new Item.Properties());
	public static final Item SILVER_INGOT = register(
			"silver_ingot", Item::new, new Item.Properties());
	public static final Item CASTLE_COIN = register(
			"castle_coin", Item::new, new Item.Properties());
	public static final Item ROYAL_RUBY = register(
			"royal_ruby", Item::new, new Item.Properties());
	public static final Item KNIGHT_EMBLEM = register(
			"knight_emblem", Item::new, new Item.Properties());
	public static final Item BANNER_POLE = register(
			"banner_pole", Item::new, new Item.Properties());

	private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties props) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, MedievalRealms.id(name));
		Item item = factory.apply(props.setId(key));
		return Registry.register(BuiltInRegistries.ITEM, key, item);
	}

	public static void initialize() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(tab -> {
			tab.accept(STEEL_INGOT);
			tab.accept(SILVER_INGOT);
			tab.accept(CASTLE_COIN);
			tab.accept(ROYAL_RUBY);
			tab.accept(KNIGHT_EMBLEM);
			tab.accept(BANNER_POLE);
		});
	}
}
