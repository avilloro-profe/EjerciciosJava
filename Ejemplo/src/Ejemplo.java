
public class Ejemplo {
	public static void main(String[] args) {
		int[] v = {1,3,2,4,5,6};
		int posInicial, posSiguiente;
		boolean ordenado = true; 
		
		for (int i = 0; i < v.length - 1; i++) {
			posInicial = v[i];
			posSiguiente = v[i+1];
			if(posInicial>posSiguiente) {
				ordenado = false;
			}
		}
		
		if(ordenado) {
			System.out.println("Está ordenado");
		}else {
			System.out.println("No está ordenado");
		}
	}

}
