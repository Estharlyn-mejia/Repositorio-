import java.util.Scanner;

public class AreaCirculo(){
    public static void Main(String []args){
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

}