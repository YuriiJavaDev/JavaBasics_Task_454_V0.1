package com.yurii.pavlenko.game.models;

/**
 * A generic container class that can store and retrieve an item of any type T.
 * @param <T> the type of item to be stored in this chest
 */
public class UniversalChest<T> {
    private T item;

    /**
     * Places an item of type T into the chest.
     */
    public void put(T item) {
        this.item = item;
    }

    /**
     * Retrieves the item from the chest and clears the chest.
     * @return the stored item of type T
     */
    public T take() {
        T temp = this.item;
        this.item = null; // Empty the chest after extraction
        return temp;
    }
}