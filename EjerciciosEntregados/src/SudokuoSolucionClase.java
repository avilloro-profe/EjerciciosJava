import java.util.Arrays;
import java.util.Iterator;

public class SudokuoSolucionClase {

	public static void mostrarMatriz(int[][] m) {
		for (int i = 0; i < m.length; i++) {
			System.out.println(Arrays.toString(m[i]));
		}
	}

	/**
	 * dada una matriz m y una columna c, me devuelve un vector que
	 * representa esa columna
	 * @param m matriz de entrada
	 * @param número de columna a devolver
	 * @return vector que representa la columna
	 */
	public static int[] columna(int[][] m, int c) {
		int[] v = new int[m.length]; // la longintud de la columna es el número de filas que tengo
		for (int i = 0; i < m.length; i++) {
			v[i] = m[i][c];
		}
		return v; 
	}
	
	/**
	 * Dado un vector que representa una fila, columna o cuadrante de una matriz, 
	 * comprobar si tiene elementos repetidos. Funciona para cualquier tipo 
	 * de vector
	 * @param v
	 * @return
	 */
	public static boolean repetidos(int[] v) {
		for (int i = 0; i < v.length -1 ; i++) {
			// Comparar v[i] con los siguientes
			for (int j = i+1; j < v.length; j++) {
				if(v[i] == v[j]) return true; 
			}
		}
		return false; 
	}

	
	/**
	 * Dado un vector que representa una fila, columna o cuadrante de una matriz, 
	 * comprobar si tiene elementos válidos de un soduko. Funciona solamente para
	 * vectores que representen fila o columna de un sudoku 
	 * @param v
	 * @return
	 */
	public static boolean repetidosv2(int[] v) {
		int[] aux = Arrays.copyOf(v, v.length);
		Arrays.sort(aux);
		int[] comparar = {1,2,3,4,5,6,7,8,9};
		return Arrays.equals(aux, comparar);

	}
	
	
	/**
	 * Dado un vector que representa una fila, columna o cuadrante de una matriz, 
	 * comprobar si tiene elementos repetidos. Funciona para cualquier tipo 
	 * de vector
	 * @param v
	 * @return
	 */
	public static boolean repetidosv3(int[] v) {
		int[] aux = v; // Para no modificar v
		Arrays.sort(aux);
		for (int i = 0; i < aux.length -1 ; i++) {
			if(aux[i] == aux[i+1]) return false;
		}
		return false; 
	}
	
	
	public static int[] cuadranteAVector(int[][] m, int fi, int ci){
		int[] v = new int[9];
		int ind = 0;
		for (int i = fi; i < fi + 3; i++) {
			for (int j = ci; j < ci + 3; j++) {
				// Rellenar v con m[i][j]
				v[ind] = m[i][j];
				ind++;
			}
		}
		return v; 
	}
	
	public static boolean sudokuCorrecto(int[][] m ) {
		//TODO: implementar
		//Si al pasar por todas las filas no se repite ningún elemento
		for (int i = 0; i < m.length; i++) {
			if(repetidos(m[i])) return false;
		}
		// Si al pasar por todas las columnas no se repite ningún elemento
		for (int i = 0; i < m[0].length; i++) {
			if(repetidos(columna(m,i))) return false;
		}
//		Si al pasar por todos los cuadrantes no se repite ningún elemento
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if(repetidos(cuadranteAVector(m,i*3,j*3))) return false;
			}
		}
		return true; 
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int[][] sudoku = new int[9][9];
		int[][] solucion = { { 8, 2, 5, 4, 9, 6, 1, 7, 3 }, { 7, 1, 3, 5, 2, 8, 9, 6, 4 },
				{ 6, 9, 4, 3, 1, 7, 2, 8, 5 }, { 9, 3, 7, 8, 5, 1, 4, 2, 6 }, { 2, 4, 6, 7, 3, 9, 5, 1, 8 },
				{ 1, 5, 8, 6, 4, 2, 3, 9, 7 }, { 3, 8, 1, 2, 6, 5, 7, 4, 9 }, { 5, 6, 2, 9, 7, 4, 8, 3, 1 },
				{ 4, 7, 9, 1, 8, 3, 6, 5, 2 } };
		
		if(sudokuCorrecto(solucion)) {
			System.out.println("Sudoku valido");
		}else {
			System.out.println("Sudoku no valido");
		}
		
	}

}
