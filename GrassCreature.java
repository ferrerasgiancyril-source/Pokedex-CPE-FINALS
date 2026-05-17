public class GrassCreature extends Creature {
    
    public GrassCreature(String name) {
        super(name, "Grass");
    }
    
    @Override
    public String makeSound() {
        return "Rustle rustle!";
    }
    
    @Override
    public String getSpecialMove() {
        return "Vine Whip";
    }
}