public class Recursividad {

    public static int digitos(int n, int d) {
       int resultado = 0;
         if (n == 0) {
            return resultado;
        } else {
             resultado = digitos(n / 10, d);
             if (n % 10 == d){
             resultado++;
             }
             return resultado;
            }
    }

 public static void main(String[] args) {
        
        int n = 153653015;
        int d = 5;
        
        int veces = digitos(n, d);
        System.out.println("Aparece " + veces + " veces");
    }

}