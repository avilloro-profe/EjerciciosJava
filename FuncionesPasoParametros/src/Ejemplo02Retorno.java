public class Ejemplo02Retorno {
    public static int modificar(int n) {
        return n + 10;
    }

    public static void main(String[] args) {
        int x = 5;
        modificar(x); // no afecta en nada al método principal
        System.out.println(x);
        x = modificar(x);
        System.out.println(x);
    }
}
