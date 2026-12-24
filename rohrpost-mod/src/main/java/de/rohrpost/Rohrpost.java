package de.rohrpost;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class Rohrpost implements ModInitializer {
    @Override
    public void onInitialize() {
        register("rohr", 0.6);
        register("geblaese", 1.2);
    }

    private static void register(String name, double speed) {
        Identifier id = Identifier.fromNamespaceAndPath("rohrpost", name);
        Block block = Registry.register(BuiltInRegistries.BLOCK, id, new TubeBlock(
                BlockBehaviour.Properties.of().strength(0.5F).noCollision().noOcclusion()
                        .setId(ResourceKey.create(Registries.BLOCK, id)), speed));
        Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block,
                new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, id))));
    }
}
