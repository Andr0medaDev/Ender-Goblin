package top.andro.ender_goblin.init;

import com.mrcrayfish.framework.api.registry.RegistryContainer;
import com.mrcrayfish.framework.api.registry.RegistryEntry;
import com.mrcrayfish.goblintraders.platform.Services;
import top.andro.ender_goblin.util.Utils;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

@RegistryContainer
public class ModItems
{
    public static final RegistryEntry<SpawnEggItem> ENDER_GOBLIN_TRADER_SPAWN_EGG = RegistryEntry.item(Utils.resource("ender_goblin_trader_spawn_egg"),
            () -> Services.PLATFORM.createSpawnEgg(ModEntities.ENDER_GOBLIN_TRADER::get, 0xC7C38D, 0x815A81, new Item.Properties()));

}
