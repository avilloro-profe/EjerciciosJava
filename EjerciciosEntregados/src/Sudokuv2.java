import java.util.Arrays;
import java.util.Iterator;

public class Sudokuv2 {

	static final int[] COMPROBAR = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };

	/**
	 * Comprueba si un vector de 9 componenetes contiene exactamente los 
	 * 9 valores válidos del sudoku
	 * @param fila
	 * @return
	 */
	public static boolean elementosOk(int[] fila) {
		int[] filaOrdenada = Arrays.copyOf(fila, 9);
		Arrays.sort(filaOrdenada);
		return Arrays.equals(filaOrdenada, COMPROBAR);
	}

	
	/**
	 * Dada una matriz y un entero, devuelve un vector correspondiente a la columna de
	 * esa matriz
	 * @param matriz
	 * @param i representa la columna i de la matriz
	 * @return la columna i 
	 */
	public static int[] columna(int[][] matriz, int i) {
		int[] columna = new int[9];
		for (int j = 0; j < 9; j++) {
			columna[j] = matriz[j][i];
			
		}
		return columna; 
	}
	
	/**
	 * Dado un cuadrante de una matriz, devuelve un vector correspondiente 
	 * a los elementos de ese cuadrante
	 * @param matriz
	 * @param fi elemento inicial de la fila del cuadrante
	 * @param ci elemento inicial de la columna del cuadrante
	 * @return el cuadrante como vector
	 */
	public static int[] cuadrante(int[][] matriz, int fi, int ci) {
		int[] vectorCuadrante = new int[9];
		int indice = 0;
		for (int i = fi; i < fi+3; i++) {
			for (int j = ci; j < ci +3 ; j++) {
				vectorCuadrante[indice]=matriz[i][j];
				indice++;
			}
		}
		return vectorCuadrante;

	}
	
	/**
	 * Comprueba si todas las filas de la matriz son elementos válidos de un sudoku
	 * @param matriz
	 * @return
	 */
	public static boolean filasCorrectas(int[][] matriz) {
		for (int i = 0; i < matriz.length; i++) {
			if (!elementosOk(matriz[i]))
				return false;
		}
		return true;
	}

	/**
	 * Comprueba si todas las columnas de la matriz son elementos válidos de un sudoku
	 * @param matriz
	 * @return
	 */
	public static boolean columnasCorrectas(int[][] matriz) {
		for (int i = 0; i < matriz.length; i++) {
			if (!elementosOk(columna(matriz,i))) return false;
		}
		return true;
	}
	
	

	/**
	 * Comprueba si todos los cuadrantes de la matriz son elementos válidos de un sudoku
	 * @param matriz
	 * @return
	 */
	public static boolean cuadrantesCorrectos(int[][] matriz) {
		for (int i = 0; i < 9; i+=3) {
			for (int j = 0; j < 9; j+=3) {
				if (!elementosOk(cuadrante(matriz,i,j))) return false;
			}
		}
		return true; 
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] sudoku = new int[9][9];
		int[][] solucion = { { 8, 2, 5, 4, 9, 6, 1, 7, 3 }, { 7, 1, 3, 5, 2, 8, 9, 6, 4 },
				{ 6, 9, 4, 3, 1, 7, 2, 8, 5 }, { 9, 3, 7, 8, 5, 1, 4, 2, 6 }, { 2, 4, 6, 7, 3, 9, 5, 1, 8 },
				{ 1, 5, 8, 6, 4, 2, 3, 9, 7 }, { 3, 8, 1, 2, 6, 5, 7, 4, 9 }, { 5, 6, 2, 9, 7, 4, 8, 3, 1 },
				{ 4, 7, 9, 1, 8, 3, 6, 5, 2 } };
		
		for (int i = 0; i < sudoku.length; i++) {
			for (int j = 0; j < sudoku[i].length; j++) {
				sudoku[i][j] = (int) (Math.random() * 9) + 1;
			}
		}
		sudoku = solucion; 

		if (filasCorrectas(sudoku) && columnasCorrectas(sudoku) && cuadrantesCorrectos(sudoku)) {
			System.out.println("El sudoku es correcto");
		} else {
			System.out.println("Sudoku incorrecto");
		}
	}

}
