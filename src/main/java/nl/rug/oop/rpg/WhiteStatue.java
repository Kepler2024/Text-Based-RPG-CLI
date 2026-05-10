package nl.rug.oop.rpg;

public class WhiteStatue extends Statue {
    public WhiteStatue(String Name, String Description, int Health, int Damage) {
        super(Name, Description, Health, Damage);
    }

    @Override
    public void inspect() {
        System.out.println(this.getDescription());
    }

    @Override
    public void applyEffect(Player player) {
        player.setMaxHealth(player.getMaxHealth() + 20);
        player.setHealth(player.getHealth() + 20);
        System.out.println("Your maximum health has increased by 20!");
    }

}
