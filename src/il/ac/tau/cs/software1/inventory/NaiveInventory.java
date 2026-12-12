package il.ac.tau.cs.software1.inventory;

import java.util.Arrays;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

    private static final int INITIAL_CAPACITY = 100;

    private Collectible[] collectibles;
    private int currentCount;

    public NaiveInventory() {
        this.collectibles = new Collectible[INITIAL_CAPACITY];
        this.currentCount = 0;
    }

    @Override
    public void collect(Collectible collectible) {
        if (currentCount >= collectibles.length) {
            collectibles = Arrays.copyOf(collectibles, collectibles.length * 2);
        }

        collectibles[currentCount] = collectible;
        currentCount++;
    }

    @Override
    public float getTotalWeight() {
        float totalWeight = 0.f;
        for (int i = 0; i < currentCount; i++) {
            totalWeight += collectibles[i].getWeight();
        }
        return totalWeight;
    }

    @Override
    public int getCurrentCount() {
        return currentCount;
    }

    // Returns the array of Collectibles that is stored in the field of this class
    public Collectible[] getCollArr() {
        return collectibles;
    }
}
