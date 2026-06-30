package top.andro.ender_goblin.init;

import com.mrcrayfish.framework.api.registry.RegistryContainer;
import com.mrcrayfish.framework.api.registry.RegistryEntry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import top.andro.ender_goblin.Reference;
import top.andro.ender_goblin.entity.EnderGoblinTrader;
import top.andro.ender_goblin.util.Utils;

import java.util.function.Function;
import java.util.function.Supplier;

@RegistryContainer
public class ModEntities {
    public static final RegistryEntry<EntityType<EnderGoblinTrader>> ENDER_GOBLIN_TRADER = build("ender_goblin_trader", EnderGoblinTrader::new, 0.5F, 1.0F);

    private static <T extends Entity> RegistryEntry<EntityType<T>> build(String name, Function<Level, T> function, float width, float height)
    {
        return RegistryEntry.entityType(Utils.resource(name), () -> EntityType.Builder.<T>of((entityType, world) -> function.apply(world), MobCategory.CREATURE).sized(width, height).build(name));
    }
}