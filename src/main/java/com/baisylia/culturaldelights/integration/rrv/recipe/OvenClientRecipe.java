package com.baisylia.culturaldelights.integration.rrv.recipe;

import cc.cassian.rrv.api.client.RecipeScreenContext;
import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.api.recipe.SlotPlacementDefinition;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import com.baisylia.culturaldelights.integration.rrv.type.OvenClientRecipeType;
import com.baisylia.culturaldelights.recipes.OvenRecipe;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.ArrayList;

public class OvenClientRecipe extends AbstractOvenClientRecipe {

    public OvenClientRecipe(OvenRecipe recipe, Identifier id) {
        super(id, getIngredients(recipe), recipe.getResultItem(), recipe.getCookTime());
    }

    private static ArrayList<SlotContent> getIngredients(OvenRecipe recipe) {
        ArrayList<SlotContent> i = new ArrayList<>();
        for (Ingredient ingredient : recipe.getIngredients()) {
            i.add(SlotContent.of(ingredient));
        }
        return i;
    }

    @Override
    public ReliableClientRecipeType getType() {
        return OvenClientRecipeType.INSTANCE;
    }

    @Override
    public void addSlots(SlotPlacementDefinition builder) {
        int start = 3;
        int offset = 18;
        int offset2 = offset + offset;
        builder.addItemSlot(start, start).bindSlot(ingredients.get(0));
        if (ingredients.size() > 1) {
            builder.addItemSlot(start + offset, start).bindSlot(ingredients.get(1));
            if (ingredients.size() > 2) {
                builder.addItemSlot(start + offset2, start).bindSlot(ingredients.get(2));
                if (ingredients.size() > 3) {
                    builder.addItemSlot(start, start + offset).bindSlot(ingredients.get(3));
                    if (ingredients.size() > 4) {
                        builder.addItemSlot(start + offset, start + offset).bindSlot(ingredients.get(4));
                        if (ingredients.size() > 5) {
                            builder.addItemSlot(start + offset2, start + offset).bindSlot(ingredients.get(5));
                            if (ingredients.size() > 6) {
                                builder.addItemSlot(start, start + offset2).bindSlot(ingredients.get(6));
                                if (ingredients.size() > 7) {
                                    builder.addItemSlot(start + offset, start + offset2).bindSlot(ingredients.get(7));
                                    if (ingredients.size() > 8) {
                                        builder.addItemSlot(start + offset2, start + offset2).bindSlot(ingredients.get(8));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        builder.addItemSlot(97, 21).bindSlot(result);
    }

    @Override
    public void addRecipeWidgets(RecipeScreenContext context) {
        drawCookTime(cookTime, context.widgets(), 50, getType().getDisplayWidth());
    }
}
