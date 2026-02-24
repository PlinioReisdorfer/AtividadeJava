package questoes_repetiçãoEnquanto;

public class MultNum {
    public static void main(String[] args) {
        int contador = 1;
        int c = 0;
        while (c < 5) {
            c++;
            if(c < 5){
                System.out.print(c + "x");
            } else{
                System.out.print(c+ "=");
            }
            contador = contador * c;

        }
        System.out.println(contador);
    }
}
