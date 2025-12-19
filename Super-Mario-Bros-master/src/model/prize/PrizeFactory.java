package model.prize;

import java.awt.image.BufferedImage;

public class PrizeFactory {

    public enum PrizeType {
        COIN, SUPER_MUSHROOM, FIRE_FLOWER, ONE_UP_MUSHROOM
    }

    public static Prize createPrize(PrizeType type, double x, double y, BufferedImage style) {
        switch(type) {
            case COIN:
                return new Coin(x, y, style, 10); // point par défaut
            case SUPER_MUSHROOM:
                return new SuperMushroom(x, y, style);
            case FIRE_FLOWER:
                return new FireFlower(x, y, style);
            case ONE_UP_MUSHROOM:
                return new OneUpMushroom(x, y, style);
            default:
                throw new IllegalArgumentException("Type inconnu : " + type);
        }
    }
}
