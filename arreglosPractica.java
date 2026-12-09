
import java.util.Scanner;

public class arreglosPractica {

    static void multiplos(int x) {

        int numeros =x;
        // Mide 30 posiciones, bueno ahora a recorrerlo.
        for (int i = 1; i <= numeros; i++) {

            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz " + i);
            } else if (i % 3 == 0) {
                System.out.println("Fizz " + i);
            } else if (i % 5 == 0) {
                System.out.println("Buzz " + i);
            } else {
                System.out.println(i);
            }
        }
    }

    static double obtenerMinimo(double arr[]) {
        double minimo = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < minimo) {
                minimo = arr[i];
            }

        }
        return minimo;
    }

    static double obtenerMaximo(double[] arr) {
        double maximo = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > maximo) {
                maximo = arr[i];
            }
        }
        return maximo;
    }

    static void imprimirArreglo(double ar[]) {
        System.out.print("(");
        for (int i = 0; i < ar.length; i++) {
            if (i < ar.length - 1) {
                System.out.print(ar[i] + ", ");
            } else {

                System.out.print(ar[i]);
            }

        }
        System.out.println(")");

    }

    static void imprimirInverso(double ar[]) {
        System.out.print("(");
        for (int i = ar.length - 1; i >= 0; i--) {
            if (i > 0) {
                System.out.print(ar[i] + ", ");

            } else {
                System.out.print(ar[i]);
            }

        }
        System.out.println(")");

    }

    static double promedio( double ar[]) {
        double contar = 0;
        double[] arregloPromedio = ar;

        for (int i = 0; i < arregloPromedio.length; i++) {
            contar = contar + arregloPromedio[i];
        }
        return contar / arregloPromedio.length;
    }


    static int leerEntero(Scanner sc){
        
        while(!sc.hasNextInt()) {
            System.out.println("Indique un numero valido mayor que 0");
            sc.next();
        }
     
        return sc.nextInt();
    }
    static double leerDoble(Scanner sc){
        
        while(!sc.hasNextDouble()) {
            System.out.println("Indique un numero");
            sc.next();
        }
     
        return sc.nextDouble();
    }


    static double[] tomarNotas(Scanner sc) {
        
        int cantidad = 0;
        System.out.println("Cuantas notas?");
          // AHORA YA VALIDAMOS EL NUMERO PARA QUE NO SEA NADA MAS QUE ENTERO
        cantidad= leerEntero(sc);
        while (cantidad<1) {
            
            cantidad=leerEntero(sc);
        }
       
      
        double[] arreglo = new double[cantidad];

        // AHORA VALIDAMOS EL NUMERO PARA QUE NO SEA MAS QUE DOBLE
        for (int i = 0; i < arreglo.length; i++) {
            System.out.println(" asigne un numero la nota #" + (i + 1));
            arreglo[i] = leerDoble(sc);
        }

       
        return arreglo;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        multiplos(30);
         double arregloResultado[]= tomarNotas(sc);
        
         
        imprimirArreglo(arregloResultado);
        System.out.println("Maximo: "+ obtenerMaximo(arregloResultado));
        System.out.println("Minimo: "+ obtenerMinimo(arregloResultado));
        System.out.println("PROMEDIO: " + (promedio(arregloResultado)));
        imprimirInverso(arregloResultado);
          sc.close();

    }

}