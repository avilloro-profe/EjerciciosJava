public class Ejemplo01Primitivo {
    public static void modificar(int n) {
        n = n + 10;
        System.out.println("Dentro: " + n);
    }

    public static void main(String[] args) {
        int x = 5;
        System.out.println("Antes: " + x);
        modificar(x);
        System.out.println("Despues: " + x);
    }
}
