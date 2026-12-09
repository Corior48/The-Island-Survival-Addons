package net.corior48.the_island_survival_addons;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;

import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradedItem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class  TheIslandSurvivalAddons implements ModInitializer {
	public static final String MOD_ID = "the_island_survival_addons";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		TradeOfferHelper.registerWanderingTraderOffers(1, factories -> {
			factories.add((entity, random) -> new TradeOffer(
					new TradedItem(Items.EMERALD, 5),
                    Optional.of(new TradedItem(Items.STICK, 15)),
					new ItemStack(Items.WARPED_FUNGUS), 3, 4, 0.04f));
			factories.add((entity, random) -> new TradeOffer(
					new TradedItem(Items.EMERALD, 5),
					new ItemStack(Items.CRIMSON_FUNGUS), 3, 4, 0.04f));
			factories.add((entity, random) -> new TradeOffer(
					new TradedItem(Items.EMERALD, 6),
					new ItemStack(Items.BAMBOO, 3), 3, 4, 0.04f));
			factories.add((entity, random) -> new TradeOffer(
					new TradedItem(Items.EMERALD, 20),
					new ItemStack(Items.WARPED_NYLIUM), 1, 4, 0.04f));
			factories.add((entity, random) -> new TradeOffer(
					new TradedItem(Items.EMERALD, 20),
					new ItemStack(Items.CRIMSON_NYLIUM), 1, 4, 0.04f));
			factories.add((entity, random) -> new TradeOffer(
					new TradedItem(Items.EMERALD, 17),
					new ItemStack(Items.SCULK_CATALYST), 2, 4, 0.04f));
		});
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
