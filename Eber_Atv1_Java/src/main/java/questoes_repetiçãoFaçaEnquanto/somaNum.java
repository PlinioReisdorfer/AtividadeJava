package questoes_repetiçãoFaçaEnquanto;

public class SomaNum {
    public static void main(String[] args) {
        int contador = 0;
        int c = 0;
        do {
            c++;
            if(c < 5){
                System.out.print(c + "+");
            } else{
                System.out.print(c+ "=");
            }
            contador = contador + c;

        }while (c < 5);
        System.out.println(contador);
    }
}
