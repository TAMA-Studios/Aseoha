package com.code.aseoha.core.registries.not_forge;

import com.code.aseoha.aseoha;
import com.code.aseoha.core.registries.forge.AseohaBlocks;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.tardis.mod.misc.Console;

public class ConsolesRegistry {
    public static final DeferredRegister<Console> CONSOLES = DeferredRegister.create(Console.class, aseoha.MODID);

    public static final RegistryObject<com.code.aseoha.core.tardis.Console> COPPER =
            CONSOLES.register("copper", () -> new com.code.aseoha.core.tardis.Console(() -> AseohaBlocks.console_copper.get().defaultBlockState(), "copperconsole"));

    public static final RegistryObject<com.code.aseoha.core.tardis.Console> CUSTARD =
            CONSOLES.register("custard", () -> new com.code.aseoha.core.tardis.Console(() -> AseohaBlocks.console_custard.get().defaultBlockState(), "custardconsole"));

    public static final RegistryObject<com.code.aseoha.core.tardis.Console> BATTLE =
            CONSOLES.register("battle", () -> new com.code.aseoha.core.tardis.Console(() -> AseohaBlocks.console_battle.get().defaultBlockState(), "battleconsole"));

    public static final RegistryObject<com.code.aseoha.core.tardis.Console> BRACKOLIN =
            CONSOLES.register("brackolin", ()-> new com.code.aseoha.core.tardis.Console(() -> AseohaBlocks.console_brackolin.get().defaultBlockState(),"brackolinconsole"));

    public static final RegistryObject<com.code.aseoha.core.tardis.Console> BLUEMARBLE =
            CONSOLES.register("bluemarble", ()-> new com.code.aseoha.core.tardis.Console(() -> AseohaBlocks.console_bluemarble.get().defaultBlockState(),"bluemarble"));

    public static final RegistryObject<com.code.aseoha.core.tardis.Console> HARTNELL =
            CONSOLES.register("hartnell", ()-> new com.code.aseoha.core.tardis.Console(() -> AseohaBlocks.console_hartnell.get().defaultBlockState(),"hartnell"));

//    public static final RegistryObject<com.code.aseoha.core.tardis.Console> TAKOMAK =
//            CONSOLES.register("takomak", ()-> new com.code.aseoha.core.tardis.Console(() -> ModBlocks.console_takomak.get().defaultBlockState(),"takomakconsole"));
}
