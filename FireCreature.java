public class FireCreature extends Creature {
    
    public FireCreature(String name) {
        super(name, "Fire");
    }
    
    @Override
    public String makeSound() {
        return "Roar!";
    }
    
    @Override
    public String getSpecialMove() {
        return "Ember";
    }
}