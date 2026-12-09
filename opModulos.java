import java.util.Scanner;

public class opModulos {

    static String leerOper(Scanner sc) {

        System.out.println("Indique la operacion");
        System.out.println("A) SUMA");
        System.out.println("B) RESTA");
        System.out.println("C) MULTIPLICACION");
        System.out.println("D) DIVISION");
        String operador = sc.next().toUpperCase();
        while (!operador.equals("A") && !operador.equals("B")
                && !operador.equals("C") && !operador.equals("D")) {
            System.out.println("Seleccione una operacion valida");
            operador = sc.next().toUpperCase();

        }
        return operador;

    }

    static double resolverOperacion(double a, double b, String op) {

        switch (op) {
            case "A":
                return a + b;

            case "B":
                return a - b;

            case "C":
                return a * b;

            case "D":
                if (b == 0) {
                    throw new IllegalArgumentException("No se puede dividir entre 0");
                }
                return a / b;

            default:
                throw new IllegalArgumentException("Seleccione una opcion valida");

        }

    }

    static double leerNum(Scanner sc) {
        System.out.println("Indique un numero ");
        while (!sc.hasNextDouble()) {
            System.out.println("No se ha ingresado un numero");
            sc.next();
        }
        return sc.nextDouble();
    }

    static boolean continuar(Scanner sc) {
        String iterador = " ";
        boolean validar = true;

        System.out.println("Hacer otra operacion? S/N");
        iterador = sc.next().toUpperCase();
        while (!iterador.equals("S") && !iterador.equals("N")) {
            System.out.println("Seleccione una opcion valida");
            iterador = sc.next().toUpperCase();
        }
        if (iterador.equals("N")) {
            return validar = false;
        } else if (iterador.equals("S")) {
            System.out.println("Continuando con la otra operacion.");
            return validar = true;

        }

        return validar;
    }

    public static void main(String[] args) {
        boolean ciclo = true;

        Scanner sc = new Scanner(System.in);

        do {
            try {

                double a = leerNum(sc);
                double b = leerNum(sc);
                String oper = leerOper(sc);

                double res = resolverOperacion(a, b, oper);

                System.out.println("EL RESULTADO ES: " + res);

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());
            }

            ciclo = continuar(sc);
        } while (ciclo);
        sc.close();
    }

}