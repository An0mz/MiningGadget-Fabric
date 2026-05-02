package com.direwolf20.mininggadgets.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class OurKeys {
    public static final KeyMapping shiftClickGuiBinding = new KeyMapping(
            "mininggadgets.text.open_gui",
            InputConstants.Type.KEYSYM,
            InputConstants.UNKNOWN.getValue(),
            "itemGroup.mininggadgets"
    );

    // Registration is done in ClientMiningGadgets.onInitializeClient()
}
