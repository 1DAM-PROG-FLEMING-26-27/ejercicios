package unidad4.clases.ejercicio08;

/*

Ash Charizard FUEGO 100
Brock Squirtle AGUA 38
Ash Pikachu ELECTRICO 10
torneo
FUEGO
ELECTRICO
fin
  
 */


public class Main {

	public static void main(String[] args) {
		Torneo torneo = new Torneo();
		String linea;
		while (!(linea = IO.readln()).equals("torneo")) {
			String[] datos = linea.split(" ");
			torneo.agregarParticipante(datos[0], datos[1],
					Pokemon.Tipos.valueOf(datos[2]), Integer.parseInt(datos[3]));
		}
		while (!(linea = IO.readln()).equals("fin"))
			torneo.iniciarCombate(Pokemon.Tipos.valueOf(linea));
		String s = torneo.toString();
		IO.println(torneo);
	}

}
