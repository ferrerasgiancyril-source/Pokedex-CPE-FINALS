import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Pokedex myPokedex = new Pokedex();
        
        // Add sample pokemons (ENCAPSULATION in action)
        myPokedex.addPokemon(new Pokemon("P001", "Pikachu", "Electric", 55));
        myPokedex.addPokemon(new Pokemon("P002", "Charizard", "Fire", 84));
        myPokedex.addPokemon(new Pokemon("P003", "Bulbasaur", "Grass", 49));
        myPokedex.addPokemon(new Pokemon("P004", "Squirtle", "Water", 48));
        
        // POLYMORPHISM: Array of Creature (parent type) holding different child objects
        Creature[] creatures = new Creature[3];
        creatures[0] = new WaterCreature("Squirtle");
        creatures[1] = new FireCreature("Charmander");
        creatures[2] = new GrassCreature("Bulbasaur");
        
        int choice;
        
        do {
            System.out.println("\n=== POKEDEX MENU ===");
            System.out.println("1. Show All Pokemon");
            System.out.println("2. Search Pokemon");
            System.out.println("3. Add Pokemon");
            System.out.println("4. Delete Pokemon");
            System.out.println("5. Show Creatures (Abstraction & Polymorphism)");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();
            
            switch(choice) {
                case 1:
                    myPokedex.showAll();
                    break;
                case 2:
                    System.out.print("Enter pokemon name: ");
                    String name = input.nextLine();
                    myPokedex.search(name);
                    break;
                case 3:
                    System.out.print("Enter ID (P001-P999): ");
                    String id = input.nextLine();
                    System.out.print("Enter name: ");
                    String newName = input.nextLine();
                    System.out.print("Enter type: ");
                    String type = input.nextLine();
                    System.out.print("Enter power: ");
                    int power = input.nextInt();
                    myPokedex.addPokemon(new Pokemon(id, newName, type, power));
                    break;
                case 4:
                    System.out.print("Enter pokemon ID to delete: ");
                    String delId = input.nextLine();
                    myPokedex.delete(delId);
                    break;
                case 5:
                    // POLYMORPHISM & ABSTRACTION in action
                    System.out.println("\n=== CREATURE COLLECTION ===");
                    System.out.println("(Demonstrates Abstraction & Polymorphism)\n");
                    
                    for (Creature c : creatures) {
                        c.displayInfo();  
                        System.out.println();
                    }
                    
                    // instanceof operator demo
                    System.out.println("--- Type Checking (instanceof) ---");
                    for (Creature c : creatures) {
                        System.out.print(c.getName() + " is ");
                        if (c instanceof WaterCreature) {
                            System.out.println("a Water type!");
                        } else if (c instanceof FireCreature) {
                            System.out.println("a Fire type!");
                        } else if (c instanceof GrassCreature) {
                            System.out.println("a Grass type!");
                        }
                    }
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while(choice != 6);
        
        input.close();
    }
}