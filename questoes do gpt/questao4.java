import java.util.Scanner;

public class questao4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int numerop = 0;
        for(int cont = 1; cont <=10; cont++){
            int n1 = teclado.nextInt();

            if (resultado(n1)){
            numerop++;
        }
        }

        

        System.out.println(numerop);


        teclado.close();
}

    public static boolean resultado(int n1){
        return n1 > 0;
    }
}
