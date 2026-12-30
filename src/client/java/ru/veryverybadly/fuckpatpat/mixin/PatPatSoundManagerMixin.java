package ru.veryverybadly.fuckpatpat.mixin;

import net.lopymine.patpat.client.resourcepack.PatPatClientSoundManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ru.veryverybadly.fuckpatpat.VolumeConfig;

@Mixin(PatPatClientSoundManager.class)
public abstract class PatPatSoundManagerMixin {
    @ModifyVariable(
            method = "playSound",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0
    )
    private static double fuckpatpat$scaleVolume(double volume) {
        return volume * VolumeConfig.get();
    }
}
