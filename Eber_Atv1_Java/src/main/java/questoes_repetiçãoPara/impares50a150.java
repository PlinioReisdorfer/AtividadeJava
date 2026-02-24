package questoes_repetiçãoPara;

public class Impares50a150 {
    public static void main(String[] args) {
        int contador = 0;
        for( int i=50 ; i<=150; i++ ){
            if(i % 2 != 0){
                System.out.println(i);
                contador = contador+1;
            }
        }
        System.out.println("impares: " + contador);

    }
}
