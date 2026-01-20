import java.util.Scanner;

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