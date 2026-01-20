public class Clase1(){
    public static void Main(String []args){
        String nombre = "Estharlyn Mejia";
        int matricula = 20230443;
        String carrera ="Ing. sistema";
        class Persona(){
            System.out.println("Nombre:" + nombre);
            System.out.println("Matricula: " + matricula );
            System.out.println("Carrera: " + carrera);
        }

    }
}





public class HolaMundo(){
    public static void Main(String []args){
        // este comando se usa para imprimir hola mundo, saltando una linea.
        System.out.println("Hola mundo. ");

        /*Este es el mensaje de bienvenida, que lo siguiente que se imprima.
        el proximo que se imprima, saltra a la derecha del mensaje. */
        System.out.print("Este es el nuevo mundo de la programacion. ");

        /**Este mensaje es el que saltra despues del ultimo que pusiste y hara un salto de linea. */
        System.out.println("Gracias")
    }

}

public class Ejercicio() {
    System.out.println("Hola")
    system.out.println("Mundo");
    int numero = 10;
}

public class Area(){
    int base = 5;
    int altura = 10;
    int area;
    
    //se usa para buscar el area
    area = base * altura;
    System.out.println("El area es: " + area);
}

public class tareasMultible(){
    //se escribe todo en la terminal
    System.out.println("Tu universidad.");
    System.out.println("6 semestre");
    System.out.println("Tu materia favorita.");
    System.out.println("2023-0443");

}

public class TiposVariables(){
    byte B = 23;
    short  S = 28377;
    int  I = 2399940;
    long  L = 9477839L;
    float F = 2.34f;
    double  D = 83.98765;
    char C = 'E';
    boolean BO = false;
}

// se usa para para poder utilizar el Scanner
import java.util.Scanner;

public class Operaciones(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Ingresar el primer numero: ");
    int num1 = sc.nextInt();
    System.out.println("Ingresar el segundo numero: ");
    int num2 = sc.nextInt();

    int suma;
    int resta;
    int multiplicacion;
    float division;
    float residuo;

    // las operaciones aritmeticas 
    suma = num1 + num2;
    resta = num1 - num2;
    multiplicacion = num1 * num2;
    division = num1/num2;
    residuo = num1 % num2;
    
    System.out.println("La suma es: " + suma);
    System.out.println("La resta es: " + resta);
    System.out.println("La multiplicacion es: " + multiplicacion);
    System.out.println("La division es: " + division);
    System.out.println("El residuo es: " + residuo);
}

public class Temperatura(){
    Scanner cf = new Scanner(System.in);
    System.out.print("Ingresar la temperatura en celsuis: ");
    float c = cf.nextInt();
    System.out.println();
    System.out.print("Ingresar la temperatura en Fahrenheit: ");
    int f = cf.nextInt();
    
    // me di cuenta que no es necesario, pero tiempo no tengo
    float F;
    float C;

    F = (c * 9/5) + 32;
    C = (f - 32) * (5/9);

    System.out.println("La temperatuara es Celsuis es: " + C);
    System.out.println("La temperatuara es Fahrenheit es: " + F);

}

public class AreaCirculo(){
    Scanner ac = new Scanner(System.in);
    System.out.println("Ingresar el Radio: ");
    float radio = ac.nextInt();
    double pi = 3.141516;
    float areaC;
    float perimetro;
    // son las formulas del area y perimetro de un circulo
    areaC = pi * radio * radio;
    perimetro = 2 * radio * radio;

}

public class nota(){
    public static void Main(String[]args){
        char letra;
        int nota = 90;
        // use una condicion para darle valor a las letras
        if (nota >= 90 && nota <= 100){
            letra = 'A';
        }
        else if (nota >= 80 && nota <= 89){
            letra = 'B';
        }
        else if (nota >= 70 && nota <= 79){
            letra = 'C';
        }
        else if (nota >= 60 && nota <= 69){
            letra = 'D';
        }
        else if (nota >= 0 && nota <= 59){
            letra = 'F';
        }
        else{
            System.out.println("no valida");
        }
    }
}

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

public class ciclos(){
    public static void Main(String []args){
        Scanner a = new Scanner(System.in);
        System.out.println("Ingresar el numero de la tabla: ");
        float tabla = a.nextInt();

        // se usa un for para darle eficiencia y la uso para multiplicar del 1 al 10.
        for (int i = 1; i <= 10; i++){
            System.out.println( tabla + " x " + i + ": " + (tabla * i));
        }
    }

}

public class Anidados {
    public static void Main(String[] args) {
        int n = 5;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}