import java.util.Scanner;
public class Texto01 {

    
static String leerFrase(Scanner sc){
    
    System.out.println("Para continuar indique una frase:");
    String frase=sc.nextLine();
    while (frase.isBlank()) {
        System.out.println("No puede estar vacio");
        frase= sc.nextLine();
    }
    return frase;
} 

static int contarPalabras(String texto){
    String[] partes = texto.trim().split("\\s+");  
    return  partes.length;
}
static int contarVocales(String texto){
   char caracterLeido;
   int conteo=0;
    for(int i=0;i<texto.length();i++){
        caracterLeido=texto.toLowerCase().charAt(i);
        if ("aeuio".indexOf(caracterLeido)>=0) {
            conteo = conteo+1;  
        }
    }
    return conteo;
}

static String obtenerInverso(String texto){

    String inverso = new StringBuilder(texto).reverse().toString();
    return inverso;
}




static boolean esPalindromo(String texto) {
    // 1. Limpiar: solo letras, en minúsculas
    StringBuilder sb = new StringBuilder();
    for (char c : texto.toLowerCase().toCharArray()) {
        if (Character.isLetter(c)) {
            sb.append(c);
        }
    }
    String limpio = sb.toString();

    // 2. Comparar con dos índices
    int izquierda = 0;
    int derecha = limpio.length()-1;
    while (izquierda < derecha) {
        if (!(limpio.charAt(izquierda)==limpio.charAt(derecha))) {
            return false; 
        }
        izquierda++;
        derecha--;
    }
    return true;
}

public static void main(String[] args) {
   
     
    Scanner sc = new Scanner(System.in);
    String frase =leerFrase(sc);
    System.out.println("Palabras en la frase: "+contarPalabras(frase));  
    System.out.println("Vocales: "+ contarVocales(frase));
    System.out.println("Cadena inversa: "+ obtenerInverso(frase)); 
    System.out.println("Es palindromo? : "+ esPalindromo(frase));
    sc.close();
}
}

 