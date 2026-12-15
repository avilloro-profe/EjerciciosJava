import java.util.Arrays;

public class Ejemplo04Reasignar {
    public static void modificar(int[] a) {
        a[0] = 99;
        a = new int[] {7, 8, 9};
        a[1] = 50;
        System.out.println("Dentro: " + Arrays.toString(a));
    }

    public static void main(String[] args) {
        int[] v = {10, 20, 30};
        modificar(v);
        System.out.println("Fuera: " + Arrays.toString(v));
    }
}
