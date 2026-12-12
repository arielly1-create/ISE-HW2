package il.ac.tau.cs.software1.pacman;

import il.ac.tau.cs.software1.components.*;

public class PacmanBonusDot extends PacmanBonus {

    private static final float BONUS_DOT_WEIGHT = 1.0f;
    private static final float BONUS_DOT_PRICE = 12.0f;

    public PacmanBonusDot(PacmanGridComponent initialPosition) {
        super(initialPosition);
        this.imageComponent = new ImageComponent("bonus-dot");
        this.bonusScore = 10;
    }

    // The two methods below belong to the Collectible interface (Question 8)
    @Override
    public float getWeight() {
        return BONUS_DOT_WEIGHT;
    }

    @Override
    public float getPrice() {
        return BONUS_DOT_PRICE;
    }
}
