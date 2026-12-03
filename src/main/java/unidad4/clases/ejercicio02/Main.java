package unidad4.clases.ejercicio02;

public class Main {
	public static void main(String[] args) {
		Hucha h = new Hucha(211);
		IO.println(h);
		int retirado = h.retirar(105);
		IO.println(h);
		IO.println(retirado);
		IO.println(h.getTotalEuros());
		IO.println(h.getCantidad(Tipo.CINCUENTA));
		
		Tipo t;
		
		t = Tipo.DIEZ;
		IO.println(t.ordinal());
	}
}
