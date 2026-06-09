public class ContieneSecuencia {
    public static void main(String[] args) {
        // 1. Creamos el objeto Scanner para leer los datos de la consola
        Scanner teclado = new Scanner(System.in);
        
        // 2. Pedimos la cadena principal (original)
        System.out.print("Cadena original: ");
        String cadenaOriginal = teclado.nextLine();
        
        // 3. Pedimos la secuencia o palabra a buscar
        System.out.print("Secuencia especificada de valores de caracteres: ");
        String secuencia = teclado.nextLine();
        
        // 4. Comprobamos si la secuencia está dentro de la cadena original
        boolean contiene = cadenaOriginal.contains(secuencia);
        
        // 5. Mostramos el resultado según el ejemplo de salida
        if (contiene) {
            System.out.println("verdadero");
        } else {
            System.out.println("falso");
        }
        
        // Cerramos el scanner
        teclado.close();
    }
}