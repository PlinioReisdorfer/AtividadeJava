package questoes_repetiçãoFaçaEnquanto;

public class MultNum {
    public static void main(String[] args) {
        int contador = 1;
        int c = 0;
        do {
            c++;
            if(c < 5){
                System.out.print(c + "x");
            } else{
                System.out.print(c+ "=");
            }
            contador = contador * c;

        } while (c < 5);
        System.out.println(contador);
    }
}
