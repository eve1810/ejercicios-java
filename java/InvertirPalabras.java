import java.util.Scanner;
public class InvertirPalabras{
    public static void main(String[] args) {
        Scanner teclado = new  Scanner(System.in);
         System.out.print ("introduce una frase: ");
         String frase = teclado.nextLine ();

         String[] palabras = frase.split(" ");
         System.out.print("resultado: ");
         for (int i = palabras.length - 1; i >= 0; i--) {
            System.out.print(palabras[i]);
            if (i > 0) {
                System.out.print(" ");
            }
        }
    }
}