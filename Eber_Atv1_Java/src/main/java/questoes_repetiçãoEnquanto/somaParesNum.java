package questoes_repetiçãoEnquanto;

public class SomaParesNum {
    public static void main(String[] args) {
        int contador = 0;
        int c = 0;
        while (c < 10) {
            c++;
            if( (c % 2 == 0 && c!=10)){
                System.out.print(c + "+");
                contador = contador + c;
            } else if (c==10){
                System.out.print(c + "=");
                contador = contador + c;
            }

        }
        System.out.println(contador);
    }
}
