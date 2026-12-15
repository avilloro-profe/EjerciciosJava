/**
 * Lee filas y columnas positivas (máximo 20). Dibuja un tablero con X y O alternando en horizontal y vertical, empezando por X.

	Ejemplo: 2, 3 → XOX / OXO
	Ejemplo: 2, 4 → XOXO / OXOX
	Comprobación adicional: 1, 1 → X
 */
public class F0022 {
	public static void main(String[] args) {
		int f = 5, c = 4;
		for (int i = 0; i < f; i++) {
			for (int j = 0; j < c; j++) {
				if ((i+j) %2 == 0 ) System.out.print('X');
				else System.out.print('O');
			}
			System.out.println();
		}
	}
	
}
