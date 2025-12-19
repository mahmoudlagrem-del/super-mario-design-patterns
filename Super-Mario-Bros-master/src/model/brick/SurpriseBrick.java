package model.brick;

import manager.GameEngine;
import model.prize.Prize;
import java.awt.image.BufferedImage;

public class SurpriseBrick extends BrickDecorator {

    private Prize prize;

    
    public SurpriseBrick(double x, double y, BufferedImage style, Prize prize) {
        super(new OrdinaryBrick(x, y, style)); // Brick décoré créé ici
        this.prize = prize;

        setBreakable(false);
        setEmpty(false);
    }

    @Override
    public Prize reveal(GameEngine engine) {
        BufferedImage newStyle = engine.getImageLoader()
                .getSubImage(
                    engine.getImageLoader().loadImage("/sprite.png"),
                    1, 2, 48, 48
                );

        if (prize != null) {
            prize.reveal();
        }

        setEmpty(true);
        setStyle(newStyle);

        Prize toReturn = prize;
        prize = null;
        return toReturn;
    }

    @Override
    public Prize getPrize() {
        return prize;
    }
}
