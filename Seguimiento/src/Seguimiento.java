public class Seguimiento {
	
	public static void main(String[] args) {
		int[] notas = { 5, 8, 4, 9, 6 };
		int suma = 10;
		double media = calcularMedia(notas);
		System.out.println("Media: " + media);
	}

	public static double calcularMedia(int[] notas) {
		int suma = 0;
		for (int i = 0; i < notas.length; i++) {
			suma += notas[i];
		}
		return (double) suma / notas.length;
	}
}
