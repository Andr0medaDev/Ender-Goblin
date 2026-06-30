package top.andro.ender_goblin.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import top.andro.ender_goblin.init.ModEntities;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class GoblinLootTableProvider extends LootTableProvider {
    public GoblinLootTableProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, Set.of(), List.of(
                new SubProviderEntry(Entity::new, LootContextParamSets.ENTITY)
        ), registries);
    }

    private static class Entity extends EntityLootSubProvider {
        protected Entity(HolderLookup.Provider registries) {
            super(FeatureFlags.REGISTRY.allFlags(), registries);
        }

        @Override
        public void generate() {}

        @Override
        public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> consumer) {
            consumer.accept(ModEntities.ENDER_GOBLIN_TRADER.get().getDefaultLootTable(), LootTable.lootTable().withPool(new LootPool.Builder()
                    .setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.CHORUS_FRUIT).apply(SetItemCountFunction
                            .setCount(UniformGenerator.between(0, 3))).apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.registries,
                            UniformGenerator.between(0.0F, 1.0F))))));
        }
    }
}
