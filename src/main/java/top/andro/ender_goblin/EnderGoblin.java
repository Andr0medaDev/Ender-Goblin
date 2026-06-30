package top.andro.ender_goblin;

import com.mrcrayfish.framework.api.event.TickEvents;
import com.mrcrayfish.framework.client.ClientBootstrap;
import com.mrcrayfish.goblintraders.entity.AbstractGoblinEntity;
import com.mrcrayfish.goblintraders.spawner.GoblinTraderSpawner;
import com.mrcrayfish.goblintraders.trades.TradeManager;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import top.andro.ender_goblin.datagen.GoblinLootTableProvider;
import top.andro.ender_goblin.datagen.GoblinTradeProvider;
import top.andro.ender_goblin.init.ModEntities;
import top.andro.ender_goblin.Bootstrap;

import java.util.concurrent.CompletableFuture;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(EnderGoblin.MOD_ID)
public class EnderGoblin {
    public static final String MOD_ID = "ender_goblin";
    public static final Logger LOGGER = LogUtils.getLogger();

    public EnderGoblin(IEventBus bus) {
        bus.addListener(this::onCommonSetup);
        bus.addListener(this::onGatherData);
        bus.addListener(this::onEntityAttributeCreation);
        NeoForge.EVENT_BUS.addListener(this::addReloadListener);
    }

    private void onCommonSetup(FMLCommonSetupEvent event)
    {
        event.enqueueWork(Bootstrap::init);
    }

    public void onGatherData(GatherDataEvent event)
    {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        generator.addProvider(event.includeServer(), new GoblinLootTableProvider(output, lookupProvider));
        generator.addProvider(event.includeServer(), new GoblinTradeProvider(output, lookupProvider));
    }

    private void onEntityAttributeCreation(EntityAttributeCreationEvent event)
    {
        event.put(ModEntities.ENDER_GOBLIN_TRADER.get(), AbstractGoblinEntity.createAttributes().build());
    }

    public void addReloadListener(AddReloadListenerEvent event)
    {
        event.addListener(TradeManager.instance());
    }
}
