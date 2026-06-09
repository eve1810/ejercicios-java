public class NumerosAmigos {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num1, num2;

        System.out.print("Ingrese el primer número: ");
        num1 = sc.nextInt();

        System.out.print("Ingrese el segundo número: ");
        num2 = sc.nextInt();


        int suma1 = sumarDivisores(num1);
        int suma2 = sumarDivisores(num2);


        System.out.println("Suma divisores de " + num1 + ": " + suma1);
        System.out.println("Suma divisores de " + num2 + ": " + suma2);


        if (suma1 == num2 && suma2 == num1) {

            System.out.println("Los números son amigos");

        } else {

            System.out.println("Los números NO son amigos");
        }


        sc.close();
    }


    public static int sumarDivisores(int numero) {

        int suma = 0;


        for (int i = 1; i < numero; i++) {

            if (numero % i == 0) {

                suma += i;
            }
        }


        return suma;
    }
}