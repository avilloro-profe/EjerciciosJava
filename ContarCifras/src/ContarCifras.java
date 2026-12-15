import java.util.Scanner;

/**
 * Ejercicio; Dado un número entero, mostrar por pantalla el número de cifras que 
 * tiene. 
 * Ej: El usuario introduce 10008. -> El programa debe escribir: 
 * "El número tiene 5 cifras"
 */


public class ContarCifras {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num;
		Scanner teclado = new Scanner(System.in);
		System.out.println("Introduce un número entero");
		num = teclado.nextInt();
		int aux = num /10 ;
		int cont = 1;
		// TODO: Contamos cifras del número
		
		while(aux != 0) {
			aux /= 10;
			cont++;
			
		}
		
		System.out.println("El número tiene " + cont +" cifras");
		
		teclado.close();
	}
}
