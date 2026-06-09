import java.util.Scanner;

public class ConvertidorVelocidad {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Introduce la velocidad en Km/h: ");
        double kmh = teclado.nextDouble();
        
        double ms = kmh / 3.6;
        
        System.out.printf("%.2f Km/h equivalen a %.2f m/s.%n", kmh, ms);
        
        teclado.close();
    }
}