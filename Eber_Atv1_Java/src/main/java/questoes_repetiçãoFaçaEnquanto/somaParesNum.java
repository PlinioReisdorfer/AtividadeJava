package questoes_repetiçãoFaçaEnquanto;

public class SomaParesNum {
    public static void main(String[] args) {
        int contador = 0;
        int c = 0;
        do {
            c++;
            if( (c % 2 == 0 && c!=10)){
                System.out.print(c + "+");
                contador = contador + c;
            } else if (c==10){
                System.out.print(c + "=");
                contador = contador + c;
            }
        } while (c < 10);
        System.out.println(contador);
    }
}
