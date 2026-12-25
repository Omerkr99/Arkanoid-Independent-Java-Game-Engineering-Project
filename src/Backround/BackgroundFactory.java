package Backround;

import Game.Sprite;

public class BackgroundFactory {

    public static Sprite create(String type) {
        switch (type) {

            case "blue_sky":
                return new BlueSkyBackground();

            case "metal":
                return new MetalBackground();

            case "space":
                return new SpaceBackground();

            case "lava":
                return new LavaBackground();

            case "forest":
                return new ForestBackground();

            default:
                return new DefaultBackground();
        }
    }
}
