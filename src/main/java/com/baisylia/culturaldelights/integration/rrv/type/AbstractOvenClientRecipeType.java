package com.baisylia.culturaldelights.integration.rrv.type;

import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import com.baisylia.culturaldelights.block.ModBlocks;
import com.baisylia.culturaldelights.integration.rrv.RRVCulturalDelightsPlugin;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

import java.util.List;

public abstract class AbstractOvenClientRecipeType implements ReliableClientRecipeType {
	@Override
	public int getDisplayWidth() {
		return 128;
	}

	@Override
	public int getDisplayHeight() {
		return 62;
	}

	@Override
	public List<ItemStack> getCraftReferences() {
		return List.of(new ItemStack(ModBlocks.OVEN.get()));
	}

	@Override
	public ItemStack getIcon() {
		return new ItemStack(ModBlocks.OVEN.get());
	}

	@Override
	public @Nullable Identifier getGuiTexture() {
		return RRVCulturalDelightsPlugin.OVEN_TEXTURE;
	}
}
