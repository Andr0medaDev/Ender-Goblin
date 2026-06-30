package top.andro.ender_goblin;

import com.mrcrayfish.framework.api.event.TickEvents;
import com.mrcrayfish.goblintraders.spawner.GoblinTraderSpawner;
import com.mrcrayfish.goblintraders.trades.TradeManager;
import net.minecraft.world.level.Level;
import top.andro.ender_goblin.init.ModEntities;

public class Bootstrap {
    public static void init()
    {
        GoblinTraderSpawner.register(ModEntities.ENDER_GOBLIN_TRADER.get(), Level.OVERWORLD, () -> Config.ENTITIES.enderGoblinTrader);

        TickEvents.START_SERVER.register(server -> {
            GoblinTraderSpawner.get(server, ModEntities.ENDER_GOBLIN_TRADER.get()).ifPresent(GoblinTraderSpawner::serverTick);
        });

        TradeManager manager = TradeManager.instance();
        manager.registerTrader(ModEntities.ENDER_GOBLIN_TRADER.get());
    }
}
