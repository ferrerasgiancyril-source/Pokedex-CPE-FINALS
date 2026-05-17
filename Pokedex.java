import java.util.ArrayList;

public class Pokedex {
    private ArrayList<Pokemon> pokemonList;
    
    public Pokedex() {
        pokemonList = new ArrayList<Pokemon>();
    }
    
    public void addPokemon(Pokemon p) {
        pokemonList.add(p);
        System.out.println(p.getName() + " added to Pokedex!");
    }
    
    public void showAll() {
        if(pokemonList.isEmpty()) {
            System.out.println("  Pokedex is empty!");
            return;
        }
        
        System.out.println("\n═══════════════════════════════════");
        System.out.println("           YOUR POKEDEX ");
        System.out.println("═══════════════════════════════════");
        
        for(int i = 0; i < pokemonList.size(); i++) {
            System.out.println("\n[" + (i+1) + "]");
            pokemonList.get(i).display();
        }
        
        System.out.println("\n Total: " + pokemonList.size() + " pokemon");
    }
    
    public void search(String name) {
        boolean found = false;
        
        for(Pokemon p : pokemonList) {
            if(p.getName().equalsIgnoreCase(name)) {
                System.out.println("\n  POKEMON FOUND!");
                p.display();
                found = true;
                break;
            }
        }
        
        if(!found) {
            System.out.println(" Pokemon '" + name + "' not found!");
        }
    }
    
    public void delete(String id) {
        for(int i = 0; i < pokemonList.size(); i++) {
            if(pokemonList.get(i).getPokemonId().equalsIgnoreCase(id)) {
                String name = pokemonList.get(i).getName();
                pokemonList.remove(i);
                System.out.println( name + " deleted from Pokedex!");
                return;
            }
        }
        System.out.println(" Pokemon with ID " + id + " not found!");
    }
}