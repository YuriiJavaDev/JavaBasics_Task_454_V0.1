## Generics: why they are needed, basic syntax.

### 1. The Problem with Raw Collections (Raw Types)

Let's dive into history for a moment. Before Java 5, all collections were omnivorous. They stored **Object** objects, and the compiler had no control over what you put in them. Want to put a string? Go ahead. A number? Why not. A cat? That's okay too.

```java
// Example of raw collections (raw types), Java before version 5
List list = new ArrayList();
    list.add("Hello");
    list.add(42);
    list.add(new Object());
```

The problem occurred when "retrieving" and using the value:

```java
String s = (String) list.get(0); // OK, it's a string
String s2 = (String) list.get(1); // BOOM! ClassCastException
```

The compiler is silent, but at runtime you get a **ClassCastException**. It's like a box labeled "apples" that contains a cup, a banana, and a hedgehog.

**Why is this bad?**

- **Errors only appear at runtime.**
- **Types are confused:** you have to manually cast objects to the correct type.
- **The code is less readable and more dangerous.**

#### Solution: Generics

Generics is a mechanism for creating classes, interfaces, and methods with type parameters. Basically, you tell a collection, "Only store strings," and the compiler strictly enforces this.

```java
List<String> words = new ArrayList<>();
    words.add("Hello");
    words.add("World");
    // words.add(42); // Compilation error! Cannot add an int to a List<String>
```

Now the compiler won't let you add anything but strings to the list. The error will be caught before the program runs.

**The main idea behind generics:**

*Ensure type safety for collections (and other things), so that errors are caught at compile time, not at runtime.*

### 2. Generics Syntax: What It Looks Like in Code

#### Specifying a Type in Angle Brackets

When creating a collection, specify the element type in **<>**:

```java
List<String> names = new ArrayList<>();
    names.add("Alice");
    names.add("Bob");
    // names.add(123); // Error: Cannot add a number to a list of strings
    
    String first = names.get(0); // No type cast needed!
```

**Classic:**

- **List<String>** — a list of strings
- **List<Integer>** — a list of integers
- **Set<Double>** — a set of floating-point numbers
- **Map<String, Integer>** — key **String**, value **Integer**

#### Why can't I just write **List**?

You can, but you lose all the benefits of generics, and the compiler will warn you:

```java
List list = new ArrayList(); // raw type — not recommended!
    list.add("Hello");
    list.add(7.5);
    String s = (String) list.get(1); // Hello, ClassCastException!
```

**Modern Java code always uses generics.**

#### Diamond Operator **<>**

Since Java 7, you can omit the type on the right if it's clear from the context:

```java
List<String> list = new ArrayList<>(); // The compiler will automatically understand that this is a <String>
```

### 3. Generics for Different Collections

#### Examples for **List, Set, Map**

```java
List<Integer> numbers = new ArrayList<>();
    numbers.add(10);
    numbers.add(20);

Set<String> uniqueNames = new HashSet<>();
    uniqueNames.add("Alice");
    uniqueNames.add("Bob");

Map<String, Integer> ages = new HashMap<>();
    ages.put("Alice", 23);
    ages.put("Bob", 31);
```

#### Example with a Custom Class

```java
class Student {
    String name;
    int age;
    // ...
}

    List<Student> students = new ArrayList<>();
        students.add(new Student());
```

### 4. Useful Tips

#### Advantages of Generics

**Type Safety.** The compiler ensures that only elements of the correct type are included in the collection.

**No need for type casting.** Before: **String s = (String) list.get(0);**. Now: **String s = list.get(0);**.

**The code is more readable and reliable.** Fewer surprises at runtime.

#### Generic Limitations

**You can't use primitive types.** Generics only work with objects, not with primitives (**int, double, boolean**). Use wrapper classes: **Integer, Double, Boolean**.

```java
List<Integer> numbers = new ArrayList<>();
    numbers.add(10); // int is automatically converted to Integer (autoboxing)
```

#### Briefly about type erasure

In Java, generics are implemented using the type erasure mechanism: after compilation, information about the type parameters is erased, and at runtime, the JVM doesn't know that it was a **List<String>** and not just a **List**. This is done for backward compatibility.

Consequence: you can't check a type parameter using **instanceof** with a specific type argument.

```java
List<String> list = new ArrayList<>();
    // if (list instanceof List<String>) { ... } // Compilation error!
```

#### Attempting to add an element of a different type results in a compilation error.

```java
List<String> words = new ArrayList<>();
    words.add("Hello");
    // words.add(123); // Compilation error: incompatible types: int cannot be converted to String

Map<String, Integer> map = new HashMap<>();
    map.put("Cat", 5);
    // map.put(3, "Elephant"); // Error: key must be String, value must be Integer
```

**And that's great:** errors are caught at compile time.

#### Not just collections

Generics can be used in your own classes and methods. For example, the generic "Box":

```java
class Box<T> {
    private T value;
    
    public void set(T value) {
        this.value = value;
    }
    public T get() {
        return value;
    }
}

    Box<String> stringBox = new Box<>();
        stringBox.set("Hello");
        System.out.println(stringBox.get());
    
    Box<Integer> intBox = new Box<>();
        intBox.set(42);
        System.out.println(intBox.get());
```

Generics are standard in collections, but you'll also encounter them elsewhere, such as in the **Stream API** and **Optional**.

### 5. Common Mistakes When Working with Generics

**Mistake №1: Using raw collections.** Writing something like List list = new ArrayList(); breaks type safety. Always specify type parameters, for example, List<String>.

**Mistake №2: Trying to use primitives.** You can't write List<int>; use List<Integer>.

**Mistake №3: Manual type casting when reading from a collection.** If you're using generics, you don't need to cast (String) list.get(i). If you do, you've violated the type somewhere.

**Mistake №4: Expecting type parameters to be available at runtime.** Due to type erasure, you can't check for type parameters using instanceof like List<String>.

**Mistake №5: Mixing different types in the same collection.** If List<String> is declared, don't try to add Integer - the compiler won't let it through, and that's a good thing.
