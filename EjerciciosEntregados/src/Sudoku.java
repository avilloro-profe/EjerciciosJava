import java.util.Arrays;
import java.util.Iterator;

public class Sudoku {

	public static boolean filaCorrecta(int[][] matriz) {
		int[] filaOrdenada = new int[9];
		for (int i = 0; i < 9; i++) {
			filaOrdenada = Arrays.copyOf(matriz[i], matriz[i].length);
			Arrays.sort(filaOrdenada);
			if (Arrays.binarySearch(filaOrdenada, i + 1) != i || Arrays.binarySearch(filaOrdenada, i + 1) == -1) {
				return false;
			}
		}
		return true;

	}

	public static boolean columnaCorrecta(int[][] matriz) {
		int[] columnaOrdenada = new int[9];
		for (int i = 0; i < 9; i++) {
			for (int j = 0; j < 9; j++) {
				columnaOrdenada[i] = matriz[j][i];
			}
		}

		Arrays.sort(columnaOrdenada);
		for (int i = 0; i < columnaOrdenada.length; i++) {
			if (Arrays.binarySearch(columnaOrdenada, i + 1) != i || Arrays.binarySearch(columnaOrdenada, i + 1) == -1) {
				return false;
			}
		}

		return true;
	}

	public static boolean cuadranteCorrecto(int[][] matriz) {
		boolean correcto = true;
		int[] cuadrante = new int[9];

		// cuadrante 1
		for (int i = 0, posicion = 0; i <= 2; i++) {
			for (int j = 0; j <= 2; j++) {
				cuadrante[posicion] = matriz[i][j];
				posicion++;
			}
		}
		Arrays.sort(cuadrante);
		for (int i = 0; i < cuadrante.length; i++) {
			if (Arrays.binarySearch(cuadrante, i + 1) != i || Arrays.binarySearch(cuadrante, i + 1) == -1) {
				correcto = false;
				break;
			}
		}
		// fin cuadrante 1

		// cuadrante 2
		for (int i = 0, posicion = 0; i <= 2; i++) {
			for (int j = 3; j <= 5; j++) {
				cuadrante[posicion] = matriz[i][j];
				posicion++;
			}
		}
		Arrays.sort(cuadrante);
		for (int i = 0; i < cuadrante.length; i++) {
			if (Arrays.binarySearch(cuadrante, i + 1) != i || Arrays.binarySearch(cuadrante, i + 1) == -1) {
				correcto = false;
				break;
			}
		}
		// fin cuadrante2

		// cuadrante 3
		for (int i = 0, posicion = 0; i <= 2; i++) {
			for (int j = 6; j <= 8; j++) {
				cuadrante[posicion] = matriz[i][j];
				posicion++;
			}
		}
		Arrays.sort(cuadrante);
		for (int i = 0; i < cuadrante.length; i++) {
			if (Arrays.binarySearch(cuadrante, i + 1) != i || Arrays.binarySearch(cuadrante, i + 1) == -1) {
				correcto = false;
				break;
			}
		}
		// fin cuadrante3

		// cuadrante 4
		for (int i = 3, posicion = 0; i <= 5; i++) {
			for (int j = 0; j <= 2; j++) {
				cuadrante[posicion] = matriz[i][j];
				posicion++;
			}
		}
		Arrays.sort(cuadrante);
		for (int i = 0; i < cuadrante.length; i++) {
			if (Arrays.binarySearch(cuadrante, i + 1) != i || Arrays.binarySearch(cuadrante, i + 1) == -1) {
				correcto = false;
				break;
			}
		}
		// fin cuadrante4

		// cuadrante 5
		for (int i = 3, posicion = 0; i <= 5; i++) {
			for (int j = 3; j <= 5; j++) {
				cuadrante[posicion] = matriz[i][j];
				posicion++;
			}
		}
		Arrays.sort(cuadrante);
		for (int i = 0; i < cuadrante.length; i++) {
			if (Arrays.binarySearch(cuadrante, i + 1) != i || Arrays.binarySearch(cuadrante, i + 1) == -1) {
				correcto = false;
				break;
			}
		}
		// fin cuadrante5

		// cuadrante 6
		for (int i = 3, posicion = 0; i <= 5; i++) {
			for (int j = 6; j <= 8; j++) {
				cuadrante[posicion] = matriz[i][j];
				posicion++;
			}
		}
		Arrays.sort(cuadrante);
		for (int i = 0; i < cuadrante.length; i++) {
			if (Arrays.binarySearch(cuadrante, i + 1) != i || Arrays.binarySearch(cuadrante, i + 1) == -1) {
				correcto = false;
				break;
			}
		}
		// fin cuadrante6

		// cuadrante 7
		for (int i = 6, posicion = 0; i <= 8; i++) {
			for (int j = 0; j <= 2; j++) {
				cuadrante[posicion] = matriz[i][j];
				posicion++;
			}
		}
		Arrays.sort(cuadrante);
		for (int i = 0; i < cuadrante.length; i++) {
			if (Arrays.binarySearch(cuadrante, i + 1) != i || Arrays.binarySearch(cuadrante, i + 1) == -1) {
				correcto = false;
				break;
			}
		}
		// fin cuadrante7

		// cuadrante 8
		for (int i = 6, posicion = 0; i <= 8; i++) {
			for (int j = 3; j <= 5; j++) {
				cuadrante[posicion] = matriz[i][j];
				posicion++;
			}
		}
		Arrays.sort(cuadrante);
		for (int i = 0; i < cuadrante.length; i++) {
			if (Arrays.binarySearch(cuadrante, i + 1) != i || Arrays.binarySearch(cuadrante, i + 1) == -1) {
				correcto = false;
				break;
			}
		}
		// fin cuadrante8

		// cuadrante 9
		for (int i = 6, posicion = 0; i <= 8; i++) {
			for (int j = 6; j <= 8; j++) {
				cuadrante[posicion] = matriz[i][j];
				posicion++;
			}
		}
		Arrays.sort(cuadrante);
		for (int i = 0; i < cuadrante.length; i++) {
			if (Arrays.binarySearch(cuadrante, i + 1) != i || Arrays.binarySearch(cuadrante, i + 1) == -1) {
				correcto = false;
				break;
			}
		}
		// fin cuadrante9

		if (correcto) {
			return true;
		}
		return false;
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
		
		if (filaCorrecta(sudoku) || columnaCorrecta(sudoku) || cuadranteCorrecto(sudoku)) {
			System.out.println("El sudoku es correcto");
		} else {
			System.out.println("Sudoku incorrecto");
		}
	}

}
