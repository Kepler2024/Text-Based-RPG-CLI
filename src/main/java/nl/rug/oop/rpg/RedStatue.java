package nl.rug.oop.rpg;

public class RedStatue extends Statue {
    public RedStatue(String Name, String Description, int Health, int Damage) {
        super(Name, Description, Health, Damage);
    }

    @Override
    public void inspect() {
        System.out.println(this.getDescription());
    }

    @Override
    public void applyEffect(Player player) {
        player.setDamage(player.getDamage() + 5);
        System.out.println("Your damage has increased by 5!");
    }

}
