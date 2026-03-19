import java.util.Scanner;

public class aula6{
    public static void main(String args[]){

        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a N1: ");
        double n1 = teclado.nextDouble();

        System.out.println("Digite a N2: ");
        double n2 = teclado.nextDouble();

        double me = (n1+n2)/2;

        System.out.println("Sua Media vale: "+ me);

        if (me >= 6.0 && me < 10.0){
            System.out.println("Parabens Aprovado!");
        }

        else if (me <= 5.9){
            System.out.println("Infelizmente, você foi reprovado :(");
        }

        else{
            System.out.println("Parabens sua nota foi incrivel!!");
        }


        teclado.close();
    }
}