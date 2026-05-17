public class Pokemon {
    // ENCAPSULATION: Private attributes (data hiding)
    private String pokemonId;
    private String name;
    private String type;
    private int power;
    
    // Constructor
    public Pokemon(String pokemonId, String name, String type, int power) {
        setPokemonId(pokemonId);
        setName(name);
        setType(type);
        setPower(power);
    }
    
    // Overloaded constructor 
    public Pokemon(String name, String type, int power) {
        this("P" + String.format("%03d", (int)(Math.random() * 1000)), name, type, power);
    }
    
    // ===== GETTERS =====
    public String getPokemonId() { return pokemonId; }
    public String getName() { return name; }
    public String getType() { return type; }
    public int getPower() { return power; }
    
    // ===== SETTERS with VALIDATION =====
    public void setPokemonId(String pokemonId) {
        if (pokemonId != null && pokemonId.matches("P[0-9]{3}")) {
            this.pokemonId = pokemonId;
        } else {
            System.out.println("Invalid ID! Using P000");
            this.pokemonId = "P000";
        }
    }
    
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Invalid name! Using Unknown");
            this.name = "Unknown";
        }
    }
    
    public void setType(String type) {
        String[] validTypes = {"Fire", "Water", "Grass", "Electric", "Normal"};
        boolean isValid = false;
        for (String t : validTypes) {
            if (t.equalsIgnoreCase(type)) {
                isValid = true;
                break;
            }
        }
        if (isValid) {
            this.type = type.substring(0,1).toUpperCase() + type.substring(1).toLowerCase();
        } else {
            System.out.println("Invalid type! Using Normal");
            this.type = "Normal";
        }
    }
    
    public void setPower(int power) {
        if (power >= 1 && power <= 150) {
            this.power = power;
        } else {
            System.out.println("Invalid power! Using 50");
            this.power = 50;
        }
    }
    
    public void display() {
        System.out.println("┌─────────────────────────┐");
        System.out.println("│ ID:    " + pokemonId);
        System.out.println("│ Name:  " + name);
        System.out.println("│ Type:  " + type);
        System.out.println("│ Power: " + power);
        System.out.println("└─────────────────────────┘");
    }
}