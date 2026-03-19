import java.util.Scanner;

public class BEE1002{
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);

        double n = 3.14159;
        double raio = scan.nextDouble();
        double area = n * Math.pow(raio, 2);

        System.out.println(String.format("A=%.4f", area));
    scan.close();
    }   
}
