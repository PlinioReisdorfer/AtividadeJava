package questoes_repetiçãoFaçaEnquanto;

public class Impares50a150 {
    public static void main(String[] args) {
        int c = 50;
        int contador = 0;
         do {
            c++;
            if(c % 2 != 0){
                System.out.println(c);
                contador = contador+1;
            }
        }while (c <= 150);
        System.out.println("impares: " + contador);
    }
}
