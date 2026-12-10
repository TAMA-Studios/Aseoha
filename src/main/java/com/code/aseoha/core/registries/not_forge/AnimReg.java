package com.code.aseoha.core.registries.not_forge;

import com.code.aseoha.aseoha;
import net.minecraftforge.registries.DeferredRegister;
import net.tardis.mod.client.animation.ExteriorAnimationEntry;
import net.tardis.mod.registries.ExteriorAnimationRegistry;

public class AnimReg extends ExteriorAnimationRegistry {

    public static final DeferredRegister<ExteriorAnimationEntry> EXTERIOR_ANIMATIONS = DeferredRegister.create(ExteriorAnimationEntry.class, aseoha.MODID);
//
//    public static final RegistryObject<ExteriorAnimationEntry> FAST_AF = EXTERIOR_ANIMATIONS.register("fast_af", () -> new ExteriorAnimationEntry(FastAFAnimation::new));

}
