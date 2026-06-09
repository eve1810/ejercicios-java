public class ComparacionCadena {
    public static void main(String[] args) { 


        String cadena1 = "Este es el ejercicio 1";
        String cadena2 = "Este es el ejercicio 2";

        int resultado = cadena1.compareTo(cadena2);

        System.out.println("Cadena 1: " + cadena1);
        System.out.println("Cadena 2: " + cadena2);

        if (resultado < 0) {
            
            System.out.println("\"" + cadena1 + "\" es menor que \"" + cadena2 + "\".");
        } else if (resultado > 0) {
            System.out.println("\"" + cadena1 + "\" es mayor que \"" + cadena2 + "\".");
        } else  {
            System.out.println("Ambas cadenas son iguales.");
        }
    }
}