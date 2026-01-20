import java.util.Scanner;

public class Menu {
    public static void Main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Salir");

            opcion = sc.nextInt();

            if (opcion >= 1 && opcion <= 4) {
                System.out.print("Primer número: ");
                double a = sc.nextDouble();
                System.out.print("Segundo número: ");
                double b = sc.nextDouble();

                switch (opcion) {
                    case 1 -> System.out.println("Resultado: " + (a + b));
                    case 2 -> System.out.println("Resultado: " + (a - b));
                    case 3 -> System.out.println("Resultado: " + (a * b));
                    case 4 -> {
                        if (b != 0)
                            System.out.println("Resultado: " + (a / b));
                        else
                            System.out.println("No se puede dividir entre cero");
                    }
                }
            }
        } while (opcion != 5);

        sc.close();
    }
}
