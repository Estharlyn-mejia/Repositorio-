import java.util.Scanner;

public class Operaciones(){
    public static void Main(String []args){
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
}
