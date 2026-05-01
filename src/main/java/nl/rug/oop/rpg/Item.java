package nl.rug.oop.rpg;

import java.util.ArrayList;

public abstract class Item implements Inspectable {
    private String description;
    private String name;


    public Item(String name, String description) {
        this.name = name;
        this.description = description;
    }

    @Override
    public void inspect() {
        System.out.println(description);
    }


    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public abstract void use(Player player);
}
