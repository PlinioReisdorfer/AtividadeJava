package questoes_repetiçãoPara;

public class SomaNum {
    public static void main(String[] args) {
        int contador = 0;
        for( int i=1 ; i<=5; i++ ){
            if(i < 5){
                System.out.print(i + "+");
            } else{
                System.out.print(i+ "=");
            }
            contador = contador + i;

        }
        System.out.println(contador);
    }
}
