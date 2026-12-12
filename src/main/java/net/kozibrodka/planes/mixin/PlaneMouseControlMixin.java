package net.kozibrodka.planes.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.kozibrodka.planes.entity.EntityPlaneNew;
import net.kozibrodka.planes.events.mod_Planes;
import net.kozibrodka.sdk_api.events.utils.WW2Plane;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.entity.player.ClientPlayerEntity;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.network.packet.PacketHelper;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(value = Minecraft.class)
public class PlaneMouseControlMixin {
    @Shadow
    public ClientPlayerEntity player;
    @Shadow
    public Screen currentScreen;
    @Shadow
    private static Minecraft INSTANCE;
    @Shadow
    public World world;


    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lorg/lwjgl/input/Keyboard;next()Z"))
    private void sdk_api_controls_tick(CallbackInfo ci) {
        if (player == null || player.dead) return;

        /// Inventory
        if (Keyboard.getEventKeyState()) {
            if (Keyboard.isKeyDown(INSTANCE.options.dropKey.code) && !inventoryKeyDown) {
                System.out.println("JESTEM raz");
                mod_Planes.useMouseControl = !mod_Planes.useMouseControl;
                if (mod_Planes.useMouseControl) {
                    INSTANCE.inGameHud.addChatMessage("Plane Mouse Control Enabled !!!");
                } else {
                    INSTANCE.inGameHud.addChatMessage("Plane Mouse Control Off");
                }
            }
            inventoryKeyDown = Keyboard.isKeyDown(INSTANCE.options.dropKey.code);
        }

        if(mod_Planes.useMouseControl && player.vehicle instanceof EntityPlaneNew plane){
//            int mouseX = Mouse.getDX();
//            int mouseY = Mouse.getDY();

            int mouseX = Mouse.getEventDX();
            int mouseY = Mouse.getEventDY();

//            System.out.println("jestem " + mouseX + "  " + mouseY);
//            System.out.println("kurwa " + Mouse.getX() + "  " + Mouse.getY());
//            System.out.println("pierdol " + Mouse.getEventDX() + "  " + Mouse.getEventDY());

            if(mouseX > 2)
            {
                for(int j1 = 0; j1 < mouseX && j1 < 5; j1++)
                {
                    plane.pressKey(11);
                }

            }
            if(mouseX < -2)
            {
                for(int k1 = 0; k1 < -mouseX && k1 < 5; k1++)
                {
                    plane.pressKey(10);
                }

            }
            if(mouseY > 2)
            {
                for(int l1 = 0; l1 < mouseY && l1 < 5; l1++)
                {
                    if(INVERTED){
                        plane.pressKey(2);
                    }else{
                        plane.pressKey(0);
                    }
                }

            }
            if(mouseY < -2)
            {
                for(int i2 = 0; i2 < -mouseY && i2 < 5; i2++)
                {
                    if(INVERTED){
                        plane.pressKey(0);
                    }else{
                        plane.pressKey(2);
                    }
                }

            }


//            player.prevYaw = player.yaw;
//            player.prevPitch = player.pitch;
//            player.setRotation(plane.yaw + 90F, plane.pitch);
        }
    }
    @Unique
    private static boolean INVERTED = false;

    @Unique
    private static boolean inventoryKeyDown = false;
}
