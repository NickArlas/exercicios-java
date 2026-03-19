import java.util.Scanner;
public class Hello{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite um numero inteiro: ");
        int a = scan.nextInt();

        System.out.println("Seu numero é: " + a);
    }
}