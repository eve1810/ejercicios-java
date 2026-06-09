public class PersonajeIndice {
    public static void main(String[] args) {
        String cadena = "¡Ejercicios de Java!";
        
        char primerCaracter = cadena.charAt(0);
        char segundoCaracter = cadena.charAt(10);
        
        System.out.println("Cadena original = " + cadena);
        System.out.println("El carácter en la posición 0 es " + primerCaracter);
        System.out.println("El carácter en la posición 10 es " + segundoCaracter);
    }
}