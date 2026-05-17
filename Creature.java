// ABSTRACT CLASS - cannot be instantiated directly
public abstract class Creature {
    protected String name;
    protected String type;
    
    public Creature(String name, String type) {
        this.name = name;
        this.type = type;
    }
    
    // ABSTRACT METHODS - must be implemented by subclasses
    public abstract String makeSound();
    public abstract String getSpecialMove();
    
    // CONCRETE METHOD - shared by all creatures
    public void displayInfo() {
        System.out.println("┌─────────────────────────┐");
        System.out.println("│ Name:  " + name);
        System.out.println("│ Type:  " + type);
        System.out.println("│ Sound: " + makeSound());
        System.out.println("│ Move:  " + getSpecialMove());
        System.out.println("└─────────────────────────┘");
    }
    
    public String getName() { return name; }
    public String getType() { return type; }
}