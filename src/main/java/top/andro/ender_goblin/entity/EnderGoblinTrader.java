package top.andro.ender_goblin.entity;

import com.mrcrayfish.goblintraders.entity.AbstractGoblinEntity;
import com.mrcrayfish.goblintraders.entity.TraderCreatureEntity;
import com.mrcrayfish.goblintraders.trades.EntityTrades;
import com.mrcrayfish.goblintraders.trades.IRaritySettings;
import com.mrcrayfish.goblintraders.trades.TradeManager;
import com.mrcrayfish.goblintraders.trades.TradeRarity;
import com.mrcrayfish.goblintraders.trades.type.BaseTrade;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.Level;
import top.andro.ender_goblin.init.ModEntities;
import top.andro.ender_goblin.Config;
import top.andro.ender_goblin.util.Utils;

import java.util.List;
import java.util.Map;

public class EnderGoblinTrader extends AbstractGoblinEntity {
    private static final ResourceLocation TEXTURE = Utils.resource("textures/entity/ender_goblin_trader.png");

    public EnderGoblinTrader(Level level) {
        super(ModEntities.ENDER_GOBLIN_TRADER.get(), level);
    }

    @Override
    public ResourceLocation getTexture() {
        return TEXTURE;
    }

    @Override
    protected void populateTradeData()
    {
        MerchantOffers offers = this.getOffers();
        EntityTrades entityTrades = TradeManager.instance().getTrades(ModEntities.ENDER_GOBLIN_TRADER.get());
        if(entityTrades != null)
        {
            Map<TradeRarity, List<BaseTrade>> tradeMap = entityTrades.map();
            for(TradeRarity rarity : TradeRarity.values())
            {
                IRaritySettings settings = Config.ENTITIES.enderGoblinTrader.trades.getSettings(rarity);
                if(settings.includeChance() <= 0.0)
                    continue;
                if(settings.includeChance() < 1.0 && this.getRandom().nextDouble() > settings.includeChance())
                    continue;
                List<BaseTrade> trades = tradeMap.get(rarity);
                int min = Math.min(settings.getMinValue(), settings.getMaxValue());
                int max = Math.max(settings.getMinValue(), settings.getMaxValue());
                int count = min + this.getRandom().nextInt(max - min + 1);
                this.addTrades(offers, trades, count, rarity.shouldShuffle());
            }
        }
    }


    @Override
    public ItemStack getFavouriteFood() {
        return new ItemStack(Items.CHORUS_FRUIT);
    }

    @Override
    public void aiStep()
    {
        if(this.isClientSide() && this.tickCount % 2 == 0)
        {
            this.level().addParticle(ParticleTypes.PORTAL, this.getX() - 0.5 + this.getRandom().nextDouble(), this.getY() + 0.5 - 0.5 + this.getRandom().nextDouble(), this.getZ() - 0.5 + this.getRandom().nextDouble(), 0, 0, 0);
        }
        super.aiStep();
    }

    @Override
    protected int getMaxRestockDelay() {
        return Config.ENTITIES.enderGoblinTrader.restockDelay.get();
    }

    @Override
    public boolean canAttackBack()
    {
        return Config.ENTITIES.enderGoblinTrader.canAttackBack.get();
    }

    @Override
    public int getAmbientSoundInterval()
    {
        return Config.ENTITIES.enderGoblinTrader.gruntNoiseInterval.get();
    }
}
