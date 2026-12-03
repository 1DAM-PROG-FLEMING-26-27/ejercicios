package unidad4.clases.ejercicio02;

public enum Tipo {
	UNO(1), DOS(2), CINCO(5), DIEZ(10), VEINTE(20), CINCUENTA(50);
	
	private int valor;
	
	Tipo(int valor) {
		this.valor = valor;
	}
	
	public int getValor() {
		return valor;
	}
}
