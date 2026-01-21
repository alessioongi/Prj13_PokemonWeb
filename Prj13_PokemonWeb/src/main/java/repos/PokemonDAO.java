package repos;

import java.util.Map;

import model.Pokemon;

public interface PokemonDAO {
	//ci possono essere solo prorieta costanti e pubbliche 

	String FIND_ALL = "SELECT * FROM pokemon";
	String ADD = "INSERT INTO pokemon (name,`type 1`,`type 2`) values (?,?,?)";
	//batick ` alt + 96 
	// metodi senza corpo : astratti e public
	
	Map<Integer, Pokemon> getPokemonMap();
	
	void addPokemon (Pokemon p);
	
	
	
}
