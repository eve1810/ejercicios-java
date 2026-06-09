import java.util.Scanner;
import java.util.Locale;

public class EjercicioDatos {
    public static void main ( String[] args) {
        Scanner teclado = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Introduce el nombre del alumno: ");
        String nombre = teclado.nextLine();

        System.out.print ("Introduce el apellido del alumno: ");
        String apellido = teclado.nextLine();

        System.out.print ("Introduce la edad del alumno: ");
        int edad = teclado.nextInt();

        System.out.print ("Introduce la nota media: ");
        double nota = teclado.nextDouble();

        System.out.println("\nEl alumno " + nombre + " " + apellido + ", de " + edad + " años de edad tiene una nota media de " + nota + ".");
        
        teclado.close();
    }
}