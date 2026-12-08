package com.baisylia.culturaldelights.refabricated.mixin;

import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Accessor;

@Pseudo
@Mixin(targets = "cc.cassian.rrv.common.builtin.campfire.CampfireClientRecipe")
public interface CampfireClientRecipeMixin {
	@Accessor
	SlotContent getInput();
	@Accessor
	SlotContent getResult();
}
