# Question 1

In step 1, you were asked to create a `Room` class with a description, which will be printed if inspected. Two software developers proposed two different implementations for the `Room` class.

The first developer proposed one implementation:

```java
public class Room {

    private String description;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
```

The second developer proposed another implementation:

```java
public class Room {
    public String description;
}
```

Both developers are discussing which implementation is better and why. Please answer the following question:

Which of these two implementations would you select? And why?

Justify your answer in at least 250 words. Please explain the consequences, benefits and drawbacks of each implementation and support it with an example.

---

Answer:
The first implementation, because it follows encapsulation by including a getter and a setter. Adding a getter and a setter method allows more flexibility such as adding its own validation, if a description needs to have non-empty descriptions with letters not just `setDescription(""). Encapsulation also makes it easier if the developer decides to change the way the getter and setter methods operate, For example: the game needs translations and it could be easily be modified. On the contrary, the downside would be more boilerplate code, since for every property, getter and setter methods must be defined inorder to follow this rule. This can increase code lines for classes with less than 2-5 properties. That is why data annotators like Lombok, helps minimize code redundancy.

For the second implementation, it might be ideal for small projects because public properties can be modified without any restriction outside of the class itself. But as the project becomes much larger, it could be less consistent because room description could be set accidentally at different parts of the program. In addition, public fields can be hard to maintain especially because it is hard to know how values are changed. The IDEA IDE includes a feature that checks the usage of a certain method. This can help track which parts of the code uses the getter and setter method, hence why encapsulation is important.

In conclusion, even if public fields is more when writing the code, this comes in a cost of technical debt especially if you decide to change how the description behaves through localization. Thus encapsulation enables the developer to keep the class robust and flexibility.

---

# Question 2

In step 2, you are asked to create two interfaces: `Inspectable` and `Interactable`.
Interfaces by definition do not have implementations. They consist of method signatures:

```java
interface Inspectable {
    void inspect();
}
```

A software developer claims that interfaces are not useful, because they do not contain implementations. Thus, we should just use classes, and we do not need to define empty interfaces.

What do you think about this opinion? Do you agree or disagree with this opinion?

Please justify your answer in at least 250 words, and support your justifications with an example.

---

Answer: I disagree with this claim. An interface simply says that any class implementing it must provide certain methods.
They are useful because they define what an object can do without saying hwo it must do it. 
This allows different classes to be used in the same way, even if they are unrelated. For example, a room, door, npc and enemy are different kinds
of objects, so it wouldn't be proper to force them all to inherit from the same class. But they can all be inspected or interacted using the interface.
In our code, NPC implements both Inspectable and Interactable. Its inspect() method prints the NPC description, while its interact(Player player) method can give the player a quest.
On the other hand, Room also implements Inspectable, but its inspect() method prints the room description and the number of doors. So both classes share the same method name,
but each class provides behavior that makes sense for itself.

This makes the code more flexible. For example, the game can call inspect() on any object that is Inspectable without needing to know whether it is a room, NPC, or door. 
If we later add a new class, such as a Chest or QuestBoard, it can implement Interactable and fit into the same design. Therefore, interfaces are useful because they create a common contract between different classes while still allowing each class to have its own implementation.
---

# Question 3

To save your game state, you were asked to use Java classes `FileOutputStream` and `ObjectOutputStream`.
These two classes are part of the Java libraries, and they are designed based on a specific design pattern.

Which design pattern do `FileOutputStream` and `ObjectOutputStream` implement?

Explain the roles of this design pattern and how `FileOutputStream` and `ObjectOutputStream` implement it. Also explain the benefit of implementing this design pattern.

---

Answer:
FileOutputStream and ObjectOutputStream are an example of the Decorator design pattern.

The Decorator pattern means you can add extra features to an object by wrapping it inside another object. The original object still does its normal job, but the new “wrapper” gives it extra abilities.
In this case, FileOutputStream is the basic stream that writes raw bytes to a file. ObjectOutputStream wraps around it and adds the ability to write whole Java objects by turning them into bytes (this process is called serialization).

The big advantage is flexibility. Java can mix and match different stream classes depending on what you need. For example, one stream writes to a file, another adds buffering, and another adds object serialization. This way, Java doesn’t need to create a separate class for every possible combination, and the code stays reusable and easy to extend.

---

# Question 4

Suppose you are using ObjectOutputStream to save the Room objects. One day you add a new field `private int difficulty;` to the Room class. When you try to load an old saved file, the program crashes.

Why does this happen?
How could you prevent this kind of crash when you change your classes in the future?

Answer in at least 150 words and explain with an example if you can.

---

Answer:

#### WHY

The reason is that I did not specify a serialVersionUID in the Room class. Specifically, when I added a new field difficulty, the serialVersionUID of the Room class, which is auto generated, changed. Then if you try to load an old saved file which contains the old serialVersionUID, the two UID wont match, which causes the program crashing.

#### HOW TO PREVENT

To prevent this kind of crash, I can specify a serialVersionUID in the Room class, like this:

```java
public class Room implements Serializable {
    private static final long serialVersionUID = 1L;
    private String description;
    private int difficulty;
    ....
```

By specifying a serialVersionUID, we can ensure that the serialVersionUID of the Room class remains the same even if we add new fields.

#### CONCLUSION

In conclusion, when we change our classes in the future, we should always specify a serialVersionUID to prevent this kind of crash. This way, we can ensure that our saved files can still be loaded even if we change our classes.

---

# Question 5

You want to add items to your game, like swords, potions, and keys.
Two developers proposed two different designs.

The first developer suggested using one single class with a type field:

```java
public class Item {
    public String type;
}
```

He argues that this is a good design because it is simple and easy to understand. He also argues that it is easy to add new types of items in the future! Additionally, serializing and deserializing the items is easy because they are all in one class.

The second developer suggested using a class hierarchy with an abstract class `Item` and subclasses for each type of item:

```java
public abstract class Item {
    public String name;
}

public class Sword extends Item {
    public int damage;
}
public class Potion extends Item {
    public int healing;
}
public class Key extends Item {
    public String keyType;
}
```

He argues that this is a better design because it is more flexible and extensible.

Which design do you believe is more appropriate in the given context? Justify your answer in at most 150 words.

---

Answer:
The second design is more appropriate.
The three items have very different properties and behaviors, which requires different fields and methods. And if we put all of these fields and methods in one class, it would be very messy and hard to maintain. However if we use a class hierarchy, we can keep the common properties and methods in the abstract class Item, and the specific properties and methods in the subclasses, which makes the code more organized and easier to maintain.

---
