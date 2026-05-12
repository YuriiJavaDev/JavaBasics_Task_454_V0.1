### Imagine you're creating magic chests for your game. These chests should be universal—they can hold anything: gold coins, mysterious scrolls, or even powerful artifacts, without requiring separate chest types.

#### - Describe such a universal chest, one that can accept and dispense any item without knowing in advance what it will contain. It should have a private field for the contents and methods for inserting and removing the item.

#### - Now create two such chests: one to hold a secret message (a string) and one to hold a magic number (an integer). Place the corresponding "treasure" in each chest. Finally, remove the contents from both chests and display them on the screen to ensure your magic containers are working as intended!

```java
public class ChestLauncherApp {
    public static void main(String[] args) {
        // Create a "universal chest" for strings
        UniversalChest<String> messageChest = new UniversalChest<>();
        messageChest.put("Secret message: "May Java be with you!"");

        // Create a "universal chest" for integers
        UniversalChest<Integer> numberChest = new UniversalChest<>();
        numberChest.put(777); // magic number

        // Extract the contents of the chests
        String secretMessage = messageChest.take();
        Integer magicNumber = numberChest.take();

        // Display the contents on the screen
        System.out.println(secretMessage);
        System.out.println(magicNumber);
    }
}

// Universal Chest: a generic class capable of storing an object of any type T
class UniversalChest<T> {
    // Private field for storing a "treasure" of type T
    // Method for placing an item in a chest
    public void put(T item) {
    }
    // Method for removing an item from a chest
    // Returns the item and "empties" the chest to emphasize the idea of extraction
    public T take() {
    }
}
```
