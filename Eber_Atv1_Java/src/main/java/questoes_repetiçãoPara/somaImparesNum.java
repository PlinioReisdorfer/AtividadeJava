package questoes_repetiçãoPara;

public class somaImparesNum {
    public static void main(String[] args) {
        int contador = 0;
        for( int i=0 ; i<10; i++ ){
            if( (i % 2 != 0 && i!=9)){
                System.out.print(i + "+");
                contador = contador + i;
            } else if (i==9){
                System.out.print(i + "=");
                contador = contador + i;
            }
        }
        System.out.println(contador);
    }
}
