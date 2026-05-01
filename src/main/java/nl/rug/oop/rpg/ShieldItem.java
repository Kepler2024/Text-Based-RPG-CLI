package nl.rug.oop.rpg;

public class ShieldItem extends Item{
    public ShieldItem(){
        super("Shield", "Blocks one enemy attack");
    }

    @Override
    public void use(Player player){
        player.activateShield();
        System.out.println("Shield activated");
    }
}
