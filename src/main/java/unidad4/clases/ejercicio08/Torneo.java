package unidad4.clases.ejercicio08;

import java.util.ArrayList;

public class Torneo {

	private final ArrayList<Entrenador> participantes = new ArrayList<>();
	
	public boolean agregarParticipante(String nombreEntrenador, String nombrePokemon,
			Pokemon.Tipos tipo, int salud) {
		Entrenador entrenador = null;
		for (Entrenador e: participantes)
			if (e.getNombre().equals(nombreEntrenador)) {
				entrenador = e;
				break;
			}
		if (entrenador == null) {
			entrenador = new Entrenador(nombreEntrenador);
			participantes.add(entrenador);
		}
		if (entrenador.getPokemon(nombrePokemon) != null)
				return false;
		entrenador.capturarPokemon(new Pokemon(nombrePokemon, salud, tipo));
		return true;
	}
	
	public void iniciarCombate(Pokemon.Tipos tipo) {
		for (Entrenador e: participantes) {
			e.combatir(tipo);
		}
	}
	
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		for (Entrenador e: participantes) {
			sb.append(e);
			sb.append("\n");
		}
		return sb.toString();
	}
	
}
