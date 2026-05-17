public class WaterCreature extends Creature {
    
    public WaterCreature(String name) {
        super(name, "Water");
    }
    
    @Override
    public String makeSound() {
        return "Splash splash!";
    }
    
    @Override
    public String getSpecialMove() {
        return "Water Gun";
    }
}