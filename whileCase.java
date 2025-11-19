public class whileCase {
    public static void main(String[] args) {
        int contador = 1;
        while (contador <= 10) {
            System.out.println("Contador: " + contador);
            contador++;
        }

        do {
            System.out.println("Contador do-while: " + contador);
            contador++;
        } while (contador<20);

        for (int cont = 20; cont<30; cont++) { // for (inicialización; condición; incremento)
            System.out.println("Contador for: " + cont);
        }
    }
}
