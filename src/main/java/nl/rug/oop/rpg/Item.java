package nl.rug.oop.rpg;

import java.util.ArrayList;

public class Item implements Inspectable {
    private String description;
    private String name;
    private ArrayList<Item> items = new ArrayList<>();

    public Item(String name, String description) {
        this.name = name;
        this.description = description;
    }

    @Override
    public void inspect() {
        System.out.println(description);
    }

    private ArrayList<Item> getItems() {
        return items;
    }

    private String getName() {
        return name;
    }

    private String getDescription() {
        return description;
    }
}
