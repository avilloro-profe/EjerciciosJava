import java.util.Iterator;

public class RecorrerPorColumnas {
	public static void main(String[] args) {
		int sumaCol;
		int sumaFil; 
		int[][] m1 = { { 8, 1, 6}, { 3, 10, 7 }, { 4, 9, 2 } };
		
		
		// Forma clásica de recorrer matriz (recorrer por filas)
		for (int f = 0; f < m1.length; f++) { // f representa fila
			sumaFil = 0; 
			for (int c = 0; c < m1[f].length; c++) { // c representa columna
				// Operaciones relacionadas con la matriz
				// m[f][c]  representa fila (f+1) y columna (c+1)
				sumaFil += m1[f][c];
			}
			System.out.println("Suma de la fila " + (f+1) + ": " + sumaFil);
		}
		
		// Recorro la matriz por columnas 
		// (supongo que todas las columnas tienen el mismo tamaño)
		// Ejemplo en el que sumamos elementos de la columna
		for (int c = 0; c < m1[0].length; c++) {
			sumaCol = 0;
			for (int f = 0; f < m1.length; f++) {
				// m[f][c] representa fila (f+1) y columna (c+1)
				sumaCol += m1[f][c];
			}
			System.out.println("Suma de la columna " + (c+1) + ": " + sumaCol);
		}
		
		
		int longitud = m1.length;
		
		for (int i = 0; i < longitud; i++) {
			for (int j = 0; j < longitud; j++) {
				m1[i][j]; // Recorrer por filas
				m1[j][i]; // Recorrer por columnas
			}
		}
		
		
		
		
		
	}
}
