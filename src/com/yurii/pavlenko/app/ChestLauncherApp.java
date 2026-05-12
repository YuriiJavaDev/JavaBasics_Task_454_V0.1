package com.yurii.pavlenko.app;

import com.yurii.pavlenko.game.models.UniversalChest;

/**
 * Main application class to demonstrate the functionality of universal chests.
 */
public class ChestLauncherApp { // Note: using your established structure for app naming

    public static void main(String[] args) {
        // Create a universal chest for strings
        UniversalChest<String> messageChest = new UniversalChest<>();
        messageChest.put("Secret message: May Java be with you!");

        // Create a universal chest for integers
        UniversalChest<Integer> numberChest = new UniversalChest<>();
        numberChest.put(777);

        // Extract the contents of the chests
        String secretMessage = messageChest.take();
        Integer magicNumber = numberChest.take();

        // Display the contents on the screen
        System.out.println(secretMessage);
        System.out.println(magicNumber);
    }
}