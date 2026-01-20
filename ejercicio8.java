import java.util.Scanner;

public class Temperatura(){
    public static void Main(String []args){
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

}