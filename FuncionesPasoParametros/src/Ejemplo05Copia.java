import java.util.Arrays;

public class Ejemplo05Copia {
    public static int[] duplicar(int[] a) {
        int[] copia = Arrays.copyOf(a, a.length);
        for (int i = 0; i < copia.length; i++) {
            copia[i] *= 2;
        }
        return copia;
    }

    public static void main(String[] args) {
        int[] v = {1, 2, 3};
        int[] resultado = duplicar(v);
       
        System.out.println(Arrays.toString(v));
        System.out.println(Arrays.toString(resultado));
    }
}
