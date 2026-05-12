# Universal Containers: Introduction to Generics (JavaBasics_Task_454_V0.1)

## 📖 Description
Creating specialized classes for every data type leads to redundant and unmaintainable code. This project introduces **Java Generics** through a "Magic Chest" metaphor. By using a type parameter `<T>`, we create a `UniversalChest` class that can securely hold any object type while maintaining compile-time type safety. This approach allows the same class logic to be reused for strings, integers, or custom objects without the risks associated with using the raw `Object` class.

## 📋 Requirements Compliance
- **Generic Implementation**: Developed a class using the `<T>` placeholder to represent a future data type.
- **Encapsulation**: Used a private field to store the "treasure," accessible only through controlled methods.
- **Type-Safe Retrieval**: Demonstrated how the compiler ensures that a `String` chest always returns a `String`.
- **State Management**: Implemented the `take()` method to return the content and clear the internal state, simulating a real extraction.

## 🚀 Architectural Stack
- Java 8+ (Generics, Encapsulation)

## 🏗️ Implementation Details
- **UniversalChest<T>**: A generic container class.
- **ChestLauncherApp**: The entry point for creating and testing specialized chests.

## 📋 Expected result
```text
Secret message: May Java be with you!
777
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_454/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── ChestLauncherApp.java
    │                 └── game/
    │                     └── models/
    │                         └── UniversalChest.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.game.models.UniversalChest;

public class ChestLauncherApp {

    public static void main(String[] args) {

        UniversalChest<String> messageChest = new UniversalChest<>();
        messageChest.put("Secret message: May Java be with you!");

        UniversalChest<Integer> numberChest = new UniversalChest<>();
        numberChest.put(777);

        String secretMessage = messageChest.take();
        Integer magicNumber = numberChest.take();

        System.out.println(secretMessage);
        System.out.println(magicNumber);
    }
}
```
```java
package com.yurii.pavlenko.game.models;

public class UniversalChest<T> {
    private T item;

    public void put(T item) {
        this.item = item;
    }

    public T take() {
        T temp = this.item;
        this.item = null;
        return temp;
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
