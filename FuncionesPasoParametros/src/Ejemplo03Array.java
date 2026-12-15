import java.util.Arrays;

public class Ejemplo03Array {
    public static void modificar(int[] a) {
    	System.out.println(a);
        a[0] = 99;
    }

    public static void main(String[] args) {
        int[] v = {10, 20, 30};
        System.out.println(v);
        modificar(v);
        System.out.println(Arrays.toString(v));
    }
}
