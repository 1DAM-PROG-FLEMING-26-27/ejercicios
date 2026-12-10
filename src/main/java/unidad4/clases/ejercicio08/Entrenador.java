package unidad4.clases.ejercicio08;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Entrenador {
	
	private final String nombre;
	private int insignias;
	private ArrayList<Pokemon> coleccionPokemons;
	
	public Entrenador(String nombre) {
		this.nombre = nombre;
		coleccionPokemons = new ArrayList<>();
		
	}

	public String getNombre() {
		return nombre;
	}


	public int getInsignias() {
		return insignias;
	}

	public void setInsignias(int insignias) {
		this.insignias = insignias;
	}

	public List<Pokemon> getColeccionPokemons() {
		return Collections.unmodifiableList(coleccionPokemons);
	}
	
	public Pokemon getPokemon(String nombre) {
		for (Pokemon p: coleccionPokemons) {
			if (p.getNombre().equals(nombre))
				return p;
		}
		return null;
	}
	
	public void ganarInsignia() {
		insignias++;
	}
	
	public void capturarPokemon(Pokemon p) {
		coleccionPokemons.add(p);
	}
	
	public int getNumPokemons() {
		return coleccionPokemons.size();
	}
	
	public void combatir(Pokemon.Tipos t) {
		boolean ganarTurno = false;
		
		for(Pokemon p : coleccionPokemons) {
			if(p.getTipo() == t) {
				ganarTurno = true;
				break;
			}
		}
		
		if (ganarTurno) {
			ganarInsignia();
		} else {
			Iterator<Pokemon> i = coleccionPokemons.iterator();
			while(i.hasNext()) {
				if(!i.next().perderSalud(10)) {
					i.remove();
				}
			}
		}
	}
	
	@Override
	public String toString() {
		return nombre + " " + insignias + " " + coleccionPokemons.size();
	}
}
