import java.util.Scanner;

public class ComparacionDistincion {
    public static void main(String[] args) {
        // 1. Creamos un objeto Scanner para leer lo que el usuario escriba
        Scanner teclado = new Scanner(System.in);
        
        // 2. Pedimos y guardamos la primera cadena
        System.out.print("Cadena 1: ");
        String cadena1 = teclado.nextLine();
        
        // 3. Pedimos y guardamos la segunda cadena
        System.out.print("Cadena 2: ");
        String cadena2 = teclado.nextLine();
        
        // 4. Comparamos las dos cadenas ignorando mayúsculas/minúsculas
        int resultado = cadena1.compareToIgnoreCase(cadena2);
        
        // 5. Evaluamos el resultado para mostrar el mensaje correcto
        if (resultado == 0) {
            System.out.println("\"" + cadena1 + "\" es igual a \"" + cadena2 + "\"");
        } else if (resultado < 0) {
            System.out.println("\"" + cadena1 + "\" va antes que \"" + cadena2 + "\" ordenado alfabéticamente.");
        } else {
            System.out.println("\"" + cadena1 + "\" va después que \"" + cadena2 + "\" ordenado alfabéticamente.");
        }
        
        // Cerramos el scanner por buena práctica
        teclado.close();
    }
}