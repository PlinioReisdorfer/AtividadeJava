package questoes_repetiçãoFaçaEnquanto;

public class Pares1a50 {
    public static void main(String[] args) {
        int c = 1;
        int contador = 0;
        do {
            c++;
            if(c % 2 == 0){
                System.out.println(c);
                contador = contador+1;
            }
        } while (c <= 50);
        System.out.println("pares: " + contador);
    }
}
