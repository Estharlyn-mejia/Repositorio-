import java.util.Scanner;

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