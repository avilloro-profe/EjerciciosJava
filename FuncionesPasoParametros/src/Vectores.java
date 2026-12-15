import java.util.Arrays;

public class Vectores {
	/**
	 * Me crea un vector de tamaño n
	 * @param n : tamaño del vector a crear
	 * @return el vector creado
	 */
	public static int[] crearVector(int n) {
		int[] v = new int[n];
		Arrays.fill(v, 10);
		return v;
	}
	
	public static void modificarVector(int[] v) {
		Arrays.fill(v, 10);
	}
	
	public static void main(String[] args) {
		int n = 10; //tamaño del vector
		int[] v = crearVector(n);
		int[] w = new int[n];
		modificarVector(w);
		
	}

}
