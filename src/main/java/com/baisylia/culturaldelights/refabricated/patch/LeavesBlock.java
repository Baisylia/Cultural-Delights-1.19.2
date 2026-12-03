package com.baisylia.culturaldelights.refabricated.patch;

import com.baisylia.culturaldelights.refabricated.util.Flammable;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;

public class LeavesBlock extends net.minecraft.world.level.block.UntintedParticleLeavesBlock implements Flammable {
	public LeavesBlock(Properties properties) {
		super(0.01f, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, 0xff70922d), AmbientLeavesBlockSoundPlayer.noAmbientSound(), properties);
	}
}
