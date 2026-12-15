import java.util.Arrays;
import java.util.Iterator;

public class MatrizDiagonal {
	
	public static void mostrarM (int[][] m) {
		for (int i = 0; i < m.length; i++) {
			System.out.println(Arrays.toString(m[i]));
		}
	}
	
	public static int[][] creaMatriz(int n) {
		int[][] m = new int[n][n];
 		for (int i = 0; i < m.length; i++) {
			m[i][i] = 1;
		}
 		return m;
	}
	
	public static void main(String[] args) {
		
		int[][] m = creaMatriz(5);
		mostrarM(m);
	}

}
