import java.util.Scanner;
public class att{
    public static void main(String [] argas){
        Scanner scan = new Scanner (System.in);
        
        
          System.out.println("Digite o valor númerico inteiro: ");
           int numeroAtividade1 = scan.nextInt();
           
           int resultado1 = (numeroAtividade1 % 2);
           
           if (resultado1 == 0) {
               System.out.println (" Seu número é par ");
           } else if (resultado1 == 1) {
               System.out.println (" Seu número é impar ");
           } else {
               System.out.println ("Não sei te dizer :/");
           }
        System.out.println ("========================================================");
        
        System.out.println("Digite o primeiro valor númerico inteiro: ");
           int numeroAtividade2 = scan.nextInt();
           
           System.out.println("Digite o segundo valor númerico inteiro: ");
           int _numeroAtividade2 = scan.nextInt();
           
           int resultado2 = (numeroAtividade2 % _numeroAtividade2);
           
           if (resultado2 == 0) {
               System.out.println (" Seu número é perfeitamente divisivel ");
           } else {
               System.out.println (" Seu número é não é perfeitamente divisivel");
           }
        
           System.out.println ("========================================================");
           
           System.out.println("Digite o primeiro valor númerico inteiro: ");
           int numeroAtividade3 = scan.nextInt();
           
           System.out.println("Digite o segundo valor númerico inteiro: ");
           int _numeroAtividade3 = scan.nextInt();
           
           int resultado3 = (numeroAtividade3 - _numeroAtividade3);
           
           if (resultado3 >= 0) {
               System.out.println (" Seu número é positivo ");
           } else {
               System.out.println (" Seu número é negativo");
           }
           
           System.out.println ("========================================================");
           
           
           System.out.println("Digite o primeiro valor númerico inteiro: ");
           int numeroAtividade4 = scan.nextInt();
           
           System.out.println("Digite o segundo valor númerico inteiro: ");
           int _numeroAtividade4 = scan.nextInt();
           
           System.out.println("Digite o terceiro valor númerico inteiro: ");
           int __numeroAtividade4 = scan.nextInt();
           
           
           if (numeroAtividade4 > _numeroAtividade4 && numeroAtividade4 > __numeroAtividade4 ) {
               System.out.println (" Seu número está acima do intervalo ");
           } else if (numeroAtividade4 < _numeroAtividade4 && numeroAtividade4 < __numeroAtividade4){
               System.out.println (" Seu número está abaixo ");
           } else if (numeroAtividade4 <= _numeroAtividade4 && numeroAtividade4 >= __numeroAtividade4){
               System.out.println (" Seu número está dentro ");
           }
           
           
           
           System.out.println("Digite uma temperatura em Celsius: ");
           int numeroAtividade5 = scan.nextInt();
           
           if (numeroAtividade5 >= 0 && numeroAtividade5 <= 100){
               System.out.println("A água está em estado liquido ");
           } else if (numeroAtividade5 <= -1){
               System.out.println("A água está em estado sólido ");
           } else{
               System.out.println("A água está em estado gasoso ");
           }

           
           
    }
}