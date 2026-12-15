import java.util.Arrays;

public class Ejemplo06Intercambio {
    public static void intercambiar(int a, int b) {
        int aux = a;
        a = b;
        b = aux;
    }

    public static void intercambiar(int[] v, int i, int j) {
        int aux = v[i];
        v[i] = v[j];
        v[j] = aux;
    }

    public static void main(String[] args) {
        int x = 3, y = 8;
        intercambiar(x, y);
        System.out.println(x + ", " + y);
        int[] v = {3, 8};
        intercambiar(v, 0, 1);
        System.out.println(Arrays.toString(v));
    }
}
