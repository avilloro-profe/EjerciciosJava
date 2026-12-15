import java.util.Scanner;

/**
 * Ejercicio; Dado un número entero, mostrar por pantalla el número de cifras que 
 * tiene. 
 * Ej: El usuario introduce 10008. -> El programa debe escribir: 
 * "El número tiene 5 cifras"
 */


public class SumarCifras {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num;
		Scanner teclado = new Scanner(System.in);
		System.out.println("Introduce un número entero");
		num = teclado.nextInt();
		int aux = num  ;
		// TODO: Contamos cifras del número
		int cont = 0;
		while(aux != 0) {
			// TODO: Quedarnos con la última cifra y sumarla
			aux /= 10;
			
		}
		
		System.out.println("La suma de las cifras es " + cont +" cifras");
		
		teclado.close();
	}
}
