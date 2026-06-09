public class ContarTigre {
    public static void main(String [] args) {
        String cancion =  "Tu lo que quieres es que me coma el tigre\n" +
                "Que me coma el tigre, que me coma el tigre\n" +
                "Mi carne morena\n" +
                "Tu lo que quieres es que me coma el tigre\n" +
                "Que me coma el tigre, que me coma el tigre\n" +
                "Que baila tan buena\n" +
                "Tu lo que quieres es que me coma el tigre\n" +
                "Que me coma el tigre, que me coma el tigre\n" +
                "Mi carne morena\n" +
                "Tu lo que quieres es que me coma el tigre\n" +
                "Que me coma el tigre, que me coma el tigre\n" +
                "Mi carne sabrosa";
        
        String cancionMayuscula = cancion.toUpperCase();

        String[] partes = cancionMayuscula.split("TIGRE");
        int totalTigres = partes.length - 1;

        int contadorT = 0;
        for (int i = 0; i < cancionMayuscula.length(); i++) {
            if (cancionMayuscula.charAt(i) == 'T') {
                contadorT++;
            } 
        } 

        System.out.println("Total de tigres: " + totalTigres);
        System.out.println("Total de letras T: " + contadorT);

    } 
} 