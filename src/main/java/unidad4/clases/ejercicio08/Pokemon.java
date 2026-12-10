package unidad4.clases.ejercicio08;

public class Pokemon {
	
	public enum Tipos {ACERO, AGUA, BICHO, DRAGON, ELECTRICO, FANTASMA, FUEGO,
		HADA, HIELO, LUCHA, NORMAL, PLANTA, PSIQUICO, ROCA, SINIESTRO, TIERRA, VENENO,
		VOLADOR
	}
	
	private final String nombre;
	private int salud;
	private final Tipos tipo;
	
	public Pokemon(String nombre, int salud, Tipos tipo) {
		this.nombre = nombre;
		this.salud = salud;
		this.tipo = tipo;
	}

	public int getSalud() {
		return salud;
	}

	public void setSalud(int salud) {
		this.salud = salud;
	}

	public String getNombre() {
		return nombre;
	}

	public Tipos getTipo() {
		return tipo;
	}
	
	public boolean perderSalud(int puntos) {
		salud -= puntos;
		return salud > 0;
	}
	
}
