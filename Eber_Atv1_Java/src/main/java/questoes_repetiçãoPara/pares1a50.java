package questoes_repetiçãoPara;

public class Pares1a50 {
    public static void main(String[] args) {
        int contador = 0;
        for( int i=1 ; i<=50; i++ ){
            if(i % 2 == 0){
                System.out.println(i);
                contador = contador+1;
            }
        }
    }
}
