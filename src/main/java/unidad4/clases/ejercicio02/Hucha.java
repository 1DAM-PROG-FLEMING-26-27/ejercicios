package unidad4.clases.ejercicio02;

import java.util.Arrays;

public class Hucha {
	
	public static final int UNO = 0;
	public static final int DOS = 1;
	public static final int CINCO = 2;
	public static final int DIEZ = 3;
	public static final int VEINTE = 4;
	public static final int CINCUENTA = 5;
	
	private int [][] dinero = {{1, 2, 5, 10, 20, 50}, {0, 0, 0, 0, 0, 0}};
	private boolean abierta;
	private String contraseña;
	private int total;

	public Hucha() {}
	
	public Hucha(int unEuro, int dosEuros, int cincoEuros, int diezEuros,
			int veinteEuros, int cincuentaEuros) {
		dinero[1][0] = unEuro;
		dinero[1][1] = dosEuros;
		dinero[1][2] = cincoEuros;
		dinero[1][3] = diezEuros;
		dinero[1][4] = veinteEuros;
		dinero[1][5] = cincuentaEuros;
		for (int j=0; j<dinero[0].length; j++)
			total += dinero[0][j] * dinero[1][j];
	}
	
	public Hucha(int euros) {
		if (euros < 0)
			throw new IllegalArgumentException();
		total = euros;
		for (int j = dinero[0].length - 1; j>=0; j--) {
			dinero[1][j] = euros / dinero[0][j];
			euros %= dinero[0][j];
		}
	}
	
	public int getCantidad(Tipo t) {
		return dinero[1][t.ordinal()];
	}
	
	public int getCantidadMonedasUnEuro() {
		return dinero[1][0];
	}
	
	public int getCantidadMonedasDosEuros() {
		return dinero[1][1];
	}
	
	public int getCantidadBilletesCincoEuros() {
		return dinero[1][2];
	}
	
	public int getCantidadBilletesDiezEuros() {
		return dinero[1][3];
	}
	
	public int getCantidadBilletesVeinteEuros() {
		return dinero[1][4];
	}
	
	public int retirar(int i, int cantidad) {
		if (i < 0 || i > 5)
			throw new IllegalArgumentException();
		int n = dinero[1][i];
		if (n >= cantidad) {
			dinero[1][i] -= cantidad;
			return cantidad;
		}
		dinero[1][i] = 0;
		return n;
	}
	
	public int retirar(int euros) {
		int total = 0;
		for (int j = dinero[0].length - 1; j>=0; j--) {
			int cantidad = euros / dinero[0][j];
			if (cantidad > dinero[1][j]) 
				cantidad = dinero[1][j];
			dinero[1][j] -= cantidad;
			int parcial = cantidad * dinero[0][j];
			total += parcial;
			euros -= parcial;
		}
		this.total -= total;
		return total;
	}

//	public int getCantidadMonedasUnEuro() {
//		return dinero[1][0];
//	}
//	
//	public int getCantidadMonedasDosEuros() {
//		return dinero[1][1];
//	}
//	
//	public int getCantidadBilletesCincoEuros() {
//		return dinero[1][2];
//	}
//	
//	public int getCantidadBilletesDiezEuros() {
//		return dinero[1][3];
//	}
//	
//	public int getCantidadBilletesVeinteEuros() {
//		return dinero[1][4];
//	}
	
	
	public int getCantidadBilletesCincuentaEuros() {
		return dinero[1][5];
	}
	
	public int getTotalEuros() {
		return total;
	}
	
	@Override
	public String toString() {
		return Arrays.toString(dinero[1]);
	}
	
}

