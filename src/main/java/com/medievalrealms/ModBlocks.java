package com.medievalrealms;

import java.util.function.Function;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemId;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {
	public static final Block CASTLE_STONE = register(
			"castle_stone", Block::new, BlockBehaviour.Properties.of().strength(2.0F, 6.0F).requiresCorrectToolForDrops());
	public static final Block CASTLE_BRICKS = register(
			"castle_bricks", Block::new, BlockBehaviour.Properties.of().strength(2.5F, 6.0F).requiresCorrectToolForDrops());
	public static final Block DARK_CASTLE_BRICKS = register(
			"dark_castle_bricks", Block::new, BlockBehaviour.Properties.of().strength(2.5F, 6.0F).requiresCorrectToolForDrops());
	public static final Block STEEL_BLOCK = register(
			"steel_block", Block::new, BlockBehaviour.Properties.of().strength(5.0F, 8.0F).requiresCorrectToolForDrops());
	public static final Block SILVER_BLOCK = register(
			"silver_block", Block::new, BlockBehaviour.Properties.of().strength(3.0F, 6.0F).requiresCorrectToolForDrops());
	public static final Block ROYAL_RUBY_BLOCK = register(
			"royal_ruby_block", Block::new, BlockBehaviour.Properties.of().strength(3.0F, 6.0F).requiresCorrectToolForDrops());
	public static final Block OAK_BEAM = register(
			"oak_beam", Block::new, BlockBehaviour.Properties.of().strength(2.0F, 3.0F).requiresCorrectToolForDrops());
	public static final Block THATCH_BLOCK = register(
			"thatch_block", Block::new, BlockBehaviour.Properties.of().strength(0.5F, 0.5F).requiresCorrectToolForDrops());

	// Catatan: .sound(...) sengaja tidak dipakai; sistem suara blok berubah di 26.4 (BlockSoundSets).
	private static Block register(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties props) {
		BlockItemId id = BlockItemId.create(MedievalRealms.id(name), MedievalRealms.id(name));
		Block block = factory.apply(props.setId(id.block()));
		Registry.register(BuiltInRegistries.BLOCK, id.block(), block);
		BlockItem blockItem = new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(id.item()));
		Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem);
		return block;
	}

	public static void initialize() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(tab -> {
			tab.accept(CASTLE_STONE.asItem());
			tab.accept(CASTLE_BRICKS.asItem());
			tab.accept(DARK_CASTLE_BRICKS.asItem());
			tab.accept(STEEL_BLOCK.asItem());
			tab.accept(SILVER_BLOCK.asItem());
			tab.accept(ROYAL_RUBY_BLOCK.asItem());
			tab.accept(OAK_BEAM.asItem());
			tab.accept(THATCH_BLOCK.asItem());
		});
	}
}
