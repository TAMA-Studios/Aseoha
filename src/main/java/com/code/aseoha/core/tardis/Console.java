package com.code.aseoha.core.tardis;

import com.code.aseoha.aseoha;
import net.minecraft.block.BlockState;
import net.minecraft.util.ResourceLocation;

import java.util.function.Supplier;

public class Console extends net.tardis.mod.misc.Console {
    private final ResourceLocation imageLocation;

    @Override
    public ResourceLocation getPreviewTexture(){ return this.imageLocation; }

    public Console(Supplier<BlockState> state, String imageLocation){this(state, new ResourceLocation(aseoha.MODID,"textures/gui/consoles/" + imageLocation + ".png"));}

    public Console(Supplier<BlockState> state, ResourceLocation imageLocation) {
        super(state, imageLocation);
        this.imageLocation = imageLocation;
    }
}
