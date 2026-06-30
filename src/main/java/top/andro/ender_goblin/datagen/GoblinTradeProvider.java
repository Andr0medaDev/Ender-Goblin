package top.andro.ender_goblin.datagen;

import com.mrcrayfish.goblintraders.datagen.TradeProvider;
import com.mrcrayfish.goblintraders.trades.TradeCost;
import com.mrcrayfish.goblintraders.trades.TradeRarity;
import com.mrcrayfish.goblintraders.trades.type.BasicTrade;
import com.mrcrayfish.goblintraders.trades.type.TreasureMapTrade;
import com.mrcrayfish.goblintraders.util.Utils;
import net.minecraft.ChatFormatting;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentPredicate;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.saveddata.maps.MapDecorationTypes;
import top.andro.ender_goblin.init.ModEntities;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

import static net.minecraft.client.renderer.RenderType.glint;

public class GoblinTradeProvider extends TradeProvider {
    public GoblinTradeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider)
    {
        super(output, lookupProvider);
    }

    @Override
    public void registerTrades(HolderLookup.Provider provider)
    {
        this.registerEnderGoblinTraderTrades(provider);
    }

    private void registerEnderGoblinTraderTrades(HolderLookup.Provider provider)
    {
        HolderLookup.RegistryLookup<Enchantment> enchantmentLookup = provider.lookupOrThrow(Registries.ENCHANTMENT);

        /* ************************************************************************************** *
         *                                     COMMON                                             *
         * ************************************************************************************** */

        this.addTrade(ModEntities.ENDER_GOBLIN_TRADER.get(), TradeRarity.COMMON, BasicTrade.Builder.create()
                .setOfferStack(new ItemStack(Items.EMERALD, 4))
                .setPaymentStack(new TradeCost(Items.ENDER_PEARL, 8, 11))
                .setPriceMultiplier(0F)
                .setMaxTrades(24)
                .setExperience(4)
                .build());
        this.addTrade(ModEntities.ENDER_GOBLIN_TRADER.get(), TradeRarity.COMMON, BasicTrade.Builder.create()
                .setOfferStack(new ItemStack(Items.EMERALD, 2))
                .setPaymentStack(new TradeCost(Items.END_STONE, 22, 32))
                .setPriceMultiplier(0F)
                .setMaxTrades(128)
                .setExperience(4)
                .build());

        /* ************************************************************************************** *
         *                                     UNCOMMON                                           *
         * ************************************************************************************** */

        this.addTrade(ModEntities.ENDER_GOBLIN_TRADER.get(), TradeRarity.UNCOMMON, BasicTrade.Builder.create()
                .setOfferStack(new ItemStack(Items.PURPUR_BLOCK, 8))
                .setPaymentStack(new TradeCost(Items.POPPED_CHORUS_FRUIT, 5,7))
                .setPriceMultiplier(0F)
                .setMaxTrades(32)
                .setExperience(4)
                .build());
        this.addTrade(ModEntities.ENDER_GOBLIN_TRADER.get(), TradeRarity.UNCOMMON, BasicTrade.Builder.create()
                .setOfferStack(new ItemStack(Items.POPPED_CHORUS_FRUIT, 4))
                .setPaymentStack(new TradeCost(Items.CHORUS_FRUIT, 2))
                .setPriceMultiplier(0F)
                .setMaxTrades(30)
                .setExperience(6)
                .build());

        /* ************************************************************************************** *
         *                                      RARE                                              *
         * ************************************************************************************** */

        this.addTrade(ModEntities.ENDER_GOBLIN_TRADER.get(), TradeRarity.RARE, BasicTrade.Builder.create()
                .setOfferStack(new ItemStack(Items.FIREWORK_ROCKET, 4))
                .setPaymentStack(new TradeCost(Items.GUNPOWDER, 1))
                .setSecondaryPaymentStack(new TradeCost(Items.PAPER, 2))
                .setMaxTrades(1)
                .setExperience(300)
                .build());

        /* ************************************************************************************** *
         *                                      EPIC                                              *
         * ************************************************************************************** */

        this.addTrade(ModEntities.ENDER_GOBLIN_TRADER.get(), TradeRarity.EPIC, BasicTrade.Builder.create()
                .setOfferStack(new ItemStack(Items.SHULKER_BOX))
                .setPaymentStack(new TradeCost(Items.SHULKER_SHELL, 1))
                .setSecondaryPaymentStack(new TradeCost(Items.EMERALD, 24))
                .setMaxTrades(1)
                .setExperience(300)
                .build());


        this.addTrade(ModEntities.ENDER_GOBLIN_TRADER.get(), TradeRarity.EPIC, BasicTrade.Builder.create()
                .setOfferStack(new ItemStack(Items.END_ROD, 8))
                .setPaymentStack(new TradeCost(Items.POPPED_CHORUS_FRUIT, 2))
                .setSecondaryPaymentStack(new TradeCost(Items.BLAZE_ROD, 1))
                .setMaxTrades(1)
                .setExperience(150)
                .build());

        this.addTrade(ModEntities.ENDER_GOBLIN_TRADER.get(), TradeRarity.EPIC, BasicTrade.Builder.create()
                .setOfferStack(tuned(durable(moreArmour(new ItemStack(Items.DIAMOND_LEGGINGS), EquipmentSlotGroup.LEGS))))
                .setPaymentStack(new TradeCost(Items.DIAMOND, 12, 16))
                .setSecondaryPaymentStack(new TradeCost(Items.DRAGON_BREATH, 2, 3))
                .setMaxTrades(1)
                .setExperience(150)
                .build());

        this.addTrade(ModEntities.ENDER_GOBLIN_TRADER.get(), TradeRarity.EPIC, BasicTrade.Builder.create()
                .setOfferStack(tuned(durable(moreArmour(new ItemStack(Items.DIAMOND_HELMET), EquipmentSlotGroup.HEAD))))
                .setPaymentStack(new TradeCost(Items.DIAMOND, 10, 13))
                .setSecondaryPaymentStack(new TradeCost(Items.DRAGON_BREATH, 1, 2))
                .setMaxTrades(1)
                .setExperience(150)
                .build());

        BuiltInRegistries.POTION.holders().forEach(potion -> {
            if(!potion.value().getEffects().isEmpty() && potion.value().getEffects().stream().allMatch(instance -> {
                return instance.getEffect().value().getCategory() == MobEffectCategory.BENEFICIAL && instance.getDuration() <= 3600;
            })) {
                this.addTrade(ModEntities.ENDER_GOBLIN_TRADER.get(), TradeRarity.EPIC, BasicTrade.Builder.create()
                        .setOfferStack(PotionContents.createItemStack(Items.POTION, potion))
                        .setPaymentStack(new TradeCost(Items.EMERALD, 2))
                        .setSecondaryPaymentStack(new TradeCost(Items.GLASS_BOTTLE, 1))
                        .setMaxTrades(4)
                        .setExperience(50)
                        .build()
                );
            }
        });

        /* ************************************************************************************** *
         *                                      LEGENDARY                                         *
         * ************************************************************************************** */

        this.addTrade(ModEntities.ENDER_GOBLIN_TRADER.get(), TradeRarity.LEGENDARY, BasicTrade.Builder.create()
                .setOfferStack(tuned(durable(new ItemStack(Items.ELYTRA))))
                .setPaymentStack(new TradeCost(Items.PHANTOM_MEMBRANE, 16))
                .setSecondaryPaymentStack(new TradeCost(Items.DIAMOND, 8))
                .setMaxTrades(1)
                .setExperience(300)
                .build());

        this.addTrade(ModEntities.ENDER_GOBLIN_TRADER.get(), TradeRarity.LEGENDARY, BasicTrade.Builder.create()
                .setOfferStack((new ItemStack(Items.DRAGON_BREATH, 3)))
                .setPaymentStack(new TradeCost(Items.GLASS_BOTTLE, 2))
                .setSecondaryPaymentStack(new TradeCost(Items.ENDER_PEARL, 12))
                .setMaxTrades(1)
                .setExperience(300)
                .build());

        this.addTrade(ModEntities.ENDER_GOBLIN_TRADER.get(), TradeRarity.LEGENDARY, BasicTrade.Builder.create()
                .setOfferStack((new ItemStack(Items.GOLDEN_APPLE, 1)))
                .setPaymentStack(new TradeCost(Items.CHORUS_FRUIT, 32))
                .setMaxTrades(1)
                .setExperience(300)
                .build());

        this.addTrade(ModEntities.ENDER_GOBLIN_TRADER.get(), TradeRarity.LEGENDARY, BasicTrade.Builder.create()
                .setOfferStack(tuned(durable(increaseReach(breakSpeed(new ItemStack(Items.NETHERITE_PICKAXE))))))
                .setPaymentStack(new TradeCost(Items.NETHERITE_PICKAXE, 1))
                .setSecondaryPaymentStack(new TradeCost(Items.NETHER_STAR, 1))
                .setMaxTrades(1)
                .setExperience(500)
                .build());

        this.addTrade(ModEntities.ENDER_GOBLIN_TRADER.get(), TradeRarity.LEGENDARY, BasicTrade.Builder.create()
                .setOfferStack(tuned(durable(increaseReach(breakSpeed(new ItemStack(Items.NETHERITE_AXE))))))
                .setPaymentStack(new TradeCost(Items.NETHERITE_AXE, 1))
                .setSecondaryPaymentStack(new TradeCost(Items.NETHER_STAR, 1))
                .setMaxTrades(1)
                .setExperience(500)
                .build());
    }

    private static ItemStack glint(ItemStack stack)
    {
        stack.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        return stack;
    }

    private static ItemStack gravity(ItemStack stack)
    {
        ItemAttributeModifiers modifiers = getModifiers(stack);
        modifiers = modifiers.withModifierAdded(Attributes.GRAVITY, new AttributeModifier(
                Utils.resource("goblins_gravity"), -Attributes.GRAVITY.value().getDefaultValue() * 0.835, AttributeModifier.Operation.ADD_VALUE
        ), EquipmentSlotGroup.FEET);
        modifiers = modifiers.withModifierAdded(Attributes.FALL_DAMAGE_MULTIPLIER, new AttributeModifier(
                Utils.resource("goblins_fall_damage"), -Attributes.FALL_DAMAGE_MULTIPLIER.value().getDefaultValue() * 0.835, AttributeModifier.Operation.ADD_VALUE
        ), EquipmentSlotGroup.FEET);
        modifiers = modifiers.withModifierAdded(Attributes.SAFE_FALL_DISTANCE, new AttributeModifier(
                Utils.resource("goblins_safe_fall"), Attributes.SAFE_FALL_DISTANCE.value().getDefaultValue() * 5, AttributeModifier.Operation.ADD_VALUE
        ), EquipmentSlotGroup.FEET);
        stack.set(DataComponents.ATTRIBUTE_MODIFIERS, modifiers);
        return stack;
    }

    private static ItemStack tuned(ItemStack stack)
    {
        stack.set(DataComponents.RARITY, Rarity.EPIC);
        stack.set(DataComponents.LORE, stack.getOrDefault(DataComponents.LORE, ItemLore.EMPTY).withLineAdded(
                Component.translatable("custom.goblintraders.tuned").withStyle(ChatFormatting.GREEN)
        ).withLineAdded(Component.translatable("custom.goblintraders.lore").withStyle(ChatFormatting.GRAY)));
        return stack;
    }

    private static ItemStack durable(ItemStack stack)
    {
        stack.set(DataComponents.MAX_DAMAGE, stack.getMaxDamage() * 10);
        return stack;
    }

    private static ItemAttributeModifiers getModifiers(ItemStack stack)
    {
        ItemAttributeModifiers modifiers = stack.get(DataComponents.ATTRIBUTE_MODIFIERS);
        if(modifiers != null && !modifiers.modifiers().isEmpty())
        {
            return modifiers;
        }
        return stack.getItem().getDefaultAttributeModifiers();
    }

    private static ItemStack moreDamage(ItemStack stack)
    {
        ItemAttributeModifiers modifiers = getModifiers(stack);
        modifiers = modifiers.withModifierAdded(Attributes.ATTACK_DAMAGE, new AttributeModifier(
                Utils.resource("goblins_damage"), 3, AttributeModifier.Operation.ADD_VALUE
        ), EquipmentSlotGroup.MAINHAND);
        modifiers = modifiers.withModifierAdded(Attributes.ATTACK_KNOCKBACK, new AttributeModifier(
                Utils.resource("goblins_knockback"), 2, AttributeModifier.Operation.ADD_VALUE
        ), EquipmentSlotGroup.MAINHAND);
        stack.set(DataComponents.ATTRIBUTE_MODIFIERS, modifiers);
        return stack;
    }

    private static ItemStack breakSpeed(ItemStack stack)
    {
        ItemAttributeModifiers modifiers = getModifiers(stack);
        modifiers = modifiers.withModifierAdded(Attributes.BLOCK_BREAK_SPEED, new AttributeModifier(
                Utils.resource("goblins_break_speed"), 1, AttributeModifier.Operation.ADD_VALUE
        ), EquipmentSlotGroup.MAINHAND);
        stack.set(DataComponents.ATTRIBUTE_MODIFIERS, modifiers);
        return stack;
    }

    private static ItemStack increaseReach(ItemStack stack)
    {
        ItemAttributeModifiers modifiers = getModifiers(stack);
        modifiers = modifiers.withModifierAdded(Attributes.BLOCK_INTERACTION_RANGE, new AttributeModifier(
                Utils.resource("goblins_block_range"), 2, AttributeModifier.Operation.ADD_VALUE
        ), EquipmentSlotGroup.MAINHAND);
        stack.set(DataComponents.ATTRIBUTE_MODIFIERS, modifiers);
        return stack;
    }

    private static ItemStack movementSpeed(ItemStack stack)
    {
        ItemAttributeModifiers modifiers = getModifiers(stack);
        modifiers = modifiers.withModifierAdded(Attributes.MOVEMENT_SPEED, new AttributeModifier(
                Utils.resource("goblins_movement"), 0.02, AttributeModifier.Operation.ADD_VALUE
        ), EquipmentSlotGroup.FEET);
        stack.set(DataComponents.ATTRIBUTE_MODIFIERS, modifiers);
        return stack;
    }

    private static ItemStack moreArmour(ItemStack stack, EquipmentSlotGroup group)
    {
        ItemAttributeModifiers modifiers = getModifiers(stack);
        modifiers = modifiers.withModifierAdded(Attributes.ARMOR, new AttributeModifier(
                Utils.resource("goblins_armour"), 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_BASE
        ), group);
        stack.set(DataComponents.ATTRIBUTE_MODIFIERS, modifiers);
        return stack;
    }

    private static ItemStack oxygenBoost(ItemStack stack)
    {
        ItemAttributeModifiers modifiers = getModifiers(stack);
        modifiers = modifiers.withModifierAdded(Attributes.OXYGEN_BONUS, new AttributeModifier(
                Utils.resource("goblins_oxygen_boost"), 5, AttributeModifier.Operation.ADD_VALUE
        ), EquipmentSlotGroup.HEAD);
        stack.set(DataComponents.ATTRIBUTE_MODIFIERS, modifiers);
        return stack;
    }

    private static ItemStack bigStep(ItemStack stack)
    {
        ItemAttributeModifiers modifiers = getModifiers(stack);
        modifiers = modifiers.withModifierAdded(Attributes.STEP_HEIGHT, new AttributeModifier(
                Utils.resource("goblins_big_step"), 0.5, AttributeModifier.Operation.ADD_VALUE
        ), EquipmentSlotGroup.FEET);
        modifiers = modifiers.withModifierAdded(Attributes.SAFE_FALL_DISTANCE, new AttributeModifier(
                Utils.resource("goblins_fall_distance"), 1, AttributeModifier.Operation.ADD_MULTIPLIED_BASE
        ), EquipmentSlotGroup.FEET);
        stack.set(DataComponents.ATTRIBUTE_MODIFIERS, modifiers);
        return stack;
    }

    private static ItemStack nameItem(ItemStack stack, Component name)
    {
        stack.set(DataComponents.ITEM_NAME, name);
        return stack;
    }

    private static ItemStack createEnchantedItem(ItemLike item, int count, Consumer<ItemEnchantments.Mutable> consumer)
    {
        ItemStack stack = new ItemStack(item, count);
        EnchantmentHelper.setEnchantments(stack, createItemEnchantments(consumer));
        return stack;
    }

    private static TradeCost createEnchantedBookCost(Consumer<ItemEnchantments.Mutable> consumer)
    {
        return new TradeCost(Items.ENCHANTED_BOOK, 1, createComponentPredicate(builder -> {
            builder.expect(DataComponents.STORED_ENCHANTMENTS, createItemEnchantments(consumer));
        }));
    }

    private static DataComponentPredicate createComponentPredicate(Consumer<DataComponentPredicate.Builder> consumer)
    {
        DataComponentPredicate.Builder builder = DataComponentPredicate.builder();
        consumer.accept(builder);
        return builder.build();
    }

    private static ItemEnchantments createItemEnchantments(Consumer<ItemEnchantments.Mutable> consumer)
    {
        ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
        consumer.accept(mutable);
        return mutable.toImmutable();
    }
}
