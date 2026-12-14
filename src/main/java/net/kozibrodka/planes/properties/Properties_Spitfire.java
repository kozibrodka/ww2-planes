package net.kozibrodka.planes.properties;

import net.kozibrodka.planes.events.mod_Planes;
import net.kozibrodka.planes.model.ModelSpitfire_125;
import net.kozibrodka.sdk_api.events.init.ww2Parts;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class Properties_Spitfire extends Plane_properties {
    public Properties_Spitfire()
    {
        longName = "Spitfire";
        name = "Spitfire";
        texture = "Spitfire";
        modelNew = new ModelSpitfire_125();
        przedmiot = mod_Planes.Spitfire;
        maxPropSpeed = 4.0F;
        takeOffSpeed = 3.0F;
        barrelX = -44;
        barrelY = 3;
        barrelZ = -44;
        bombXOffset = 0;
        bombYOffset = 16;
        bombZOffset = 0;
        propellerX = -54;
        propellerY = 0;
        propellerZ = 0;
        hasGuns = true;
        hasBombs = true;
        planeShootDelay = 2;
        planeBombDelay = 20;
        numCargoSlots = 0;
        numBulletSlots = 5;
        numBombSlots = 3;
        numRocketSlots = 4;
        planeHealth = 500;
        turnLeftModifier = 4.0D;
        turnRightModifier = 4.0D;
        lookUpModifier = 2.0D;
        lookDownModifier = 2.0D;
        acceleration = 3.0D;
        decceleration = 3.0D;
        maxHeight = 125;
        startSound = "planes:propstart";
        startSoundLength = 20;
        propSound = "planes:propsound";
        propSoundLength = 30;
        shootSound = "planes:bullet";
        bombSound = "planes:bomb";
        playerYOffset = 0D;
        numPassengers = 0;
        if(numPassengers > 0)
        {
            seatsX = new int[numPassengers];
            seatsY = new int[numPassengers];
            seatsZ = new int[numPassengers];
        }
        passengerL = 0;
        if(passengerL > 0)
        {
            seatsX[passengerL] = 0;
            seatsY[passengerL] = 0;
            seatsZ[passengerL] = 0;
        }

        item_propeller =  new ItemStack(ww2Parts.metalPropeller.id, 1, 0);
        item_cockpit =  new ItemStack(ww2Parts.metalCockpit.id, 1, 0);
        item_wings = new ItemStack(ww2Parts.metalWingMG.id,1,0);
        item_guns =  new ItemStack(Item.EGG.id, 1, 0);
        item_tail =  new ItemStack(ww2Parts.metalTail.id, 1, 0);
        item_bay =  new ItemStack(ww2Parts.bombBay.id, 1, 0);
        dyeColor = 2;
        itemlist1 = "DDW D";
        itemlist2 = "TBCEP";
        itemlist3 = "DDW D";
        planeFuelAdd = 1000;

        sloped = false;
        oldClassic = true;
        standingOko = (1.8F / 2.0F) - 0.17F;
        planeWidth = 6F;
        planeHeight = 1.8F;
        playerYOffset = 3.0D;
    }

}
