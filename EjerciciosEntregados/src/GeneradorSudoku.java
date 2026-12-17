import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GeneradorSudoku {

    private static final int TAMANO = 9;

    public static int[][] generarTableroCompleto() {
        int[][] tablero = new int[TAMANO][TAMANO];

        // 1. Rellenar los 3 bloques diagonales de 3x3 al azar
        for (int i = 0; i < TAMANO; i += 3) {
            llenarBloque(tablero, i, i);
        }

        // 2. Completar el resto mediante backtracking
        resolver(tablero);
        return tablero;
    }

    private static void llenarBloque(int[][] tablero, int filaInicio, int colInicio) {
        List<Integer> nums = obtenerNumerosAleatorios();
        int idx = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[filaInicio + i][colInicio + j] = nums.get(idx++);
            }
        }
    }

    private static boolean resolver(int[][] tablero) {
        for (int fila = 0; fila < TAMANO; fila++) {
            for (int col = 0; col < TAMANO; col++) {
                if (tablero[fila][col] == 0) {
                    List<Integer> candidatos = obtenerNumerosAleatorios();
                    for (int num : candidatos) {
                        if (esValido(tablero, fila, col, num)) {
                            tablero[fila][col] = num;
                            if (resolver(tablero)) {
                                return true;
                            }
                            tablero[fila][col] = 0; // Retroceder (backtrack)
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean esValido(int[][] tablero, int fila, int col, int num) {
        // Comprobar fila y columna
        for (int i = 0; i < TAMANO; i++) {
            if (tablero[fila][i] == num || tablero[i][col] == num) {
                return false;
            }
        }

        // Comprobar bloque 3x3
        int inicioFila = (fila / 3) * 3;
        int inicioCol = (col / 3) * 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[inicioFila + i][inicioCol + j] == num) {
                    return false;
                }
            }
        }
        return true;
    }

    private static List<Integer> obtenerNumerosAleatorios() {
        List<Integer> nums = new ArrayList<>(TAMANO);
        for (int i = 1; i <= TAMANO; i++) {
            nums.add(i);
        }
        Collections.shuffle(nums);
        return nums;
    }

    public static void imprimirTablero(int[][] tablero) {
        for (int i = 0; i < TAMANO; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("------+-------+------");
            }
            for (int j = 0; j < TAMANO; j++) {
                if (j % 3 == 0 && j != 0) {
                    System.out.print("| ");
                }
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] sudoku = generarTableroCompleto();
        imprimirTablero(sudoku);
    }
}
