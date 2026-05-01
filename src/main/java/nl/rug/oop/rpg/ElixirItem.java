package nl.rug.oop.rpg;

public class ElixirItem extends Item {

    public ElixirItem() {
        super("Elixir", "Heals 1HP");
    }

    public void use(Player player){
        player.heal(1);
        System.out.println("You used an elixir!");
    }
}
