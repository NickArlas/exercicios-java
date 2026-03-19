import java.util.Scanner;

public class main{
    
    public static void main(String [] args){
        
        String opcao = "0";
        while (opcao != "9") {
            opcao = menu();
            
            if (opcao.equals ("1")){
                adicao();
            }
            else if (opcao.equals ("2")){
                subtracao();
            }
            else if (opcao.equals ("3")){
                multiplicacao();
            }
            else if (opcao.equals ("4")){
                divisao();
            }
            else if (opcao.equals ("5")){
                modulo();
            }
            else if (opcao.equals ("6")){
                exponenciacao();
            }
            else if (opcao.equals ("9")){
                System.out.println(" Saindo do programa.... ");
                break;
            }
            else {
                System.out.println(" Opção inválida ");
            }
        }
        
        
        
        
        
        
        
        
        
        
        

    }
            public static String menu() {
                System.out.println("==============Calculadora==============");
                System.out.println("1- Adição");
                System.out.println("2- Subtração");
                System.out.println("3- Multiplicação");
                System.out.println("4- Divisão");
                System.out.println("5- Modulo");
                System.out.println("6- Exponenciação");
                System.out.println("9- Sair");
                
                Scanner escolha = new Scanner(System.in);
                System.out.println("Escolha a opção deseja: ");
                String item = escolha.nextLine();
                
                return item;
                
            }
            
            public static void adicao(){
                Scanner scan = new Scanner(System.in);

                
                System.out.println("Digite o primeiro número: ");
                int num1 = scan.nextInt();
                System.out.println("Digite o segundo número: ");
                int num2 = scan.nextInt();
                
                System.out.println(String.format("O resultado da adição entre %d + %d = %d", num1, num2, (num1 + num2)));
                
            }
            
              public static void subtracao(){
                Scanner scan = new Scanner(System.in);

                
                System.out.println("Digite o primeiro número: ");
                int num1 = scan.nextInt();
                System.out.println("Digite o segundo número: ");
                int num2 = scan.nextInt();
                
                System.out.println(String.format("O resultado da subtração entre %d - %d = %d", num1, num2, (num1 - num2)));
                
            }
            
              public static void multiplicacao(){
                Scanner scan = new Scanner(System.in);

                
                System.out.println("Digite o primeiro número: ");
                int num1 = scan.nextInt();
                System.out.println("Digite o segundo número: ");
                int num2 = scan.nextInt();
                
                System.out.println(String.format("O resultado da multiplicação entre %d * %d = %d", num1, num2, (num1 * num2)));
                
            }
            
              public static void divisao(){
                Scanner scan = new Scanner(System.in);

                
                System.out.println("Digite o primeiro número: ");
                int num1 = scan.nextInt();
                System.out.println("Digite o segundo número: ");
                int num2 = scan.nextInt();
                
                System.out.println(String.format("O resultado da divisao entre %d / %d = %d", num1, num2, (num1 / num2)));
                
            }
            
             public static void modulo(){
                Scanner scan = new Scanner(System.in);

                
                System.out.println("Digite o primeiro número: ");
                int num1 = scan.nextInt();
                System.out.println("Digite o segundo número: ");
                int num2 = scan.nextInt();
                
                System.out.println(String.format("O resultado do modulo entre %d mod %d = %d", num1, num2, (num1 % num2)));
                
            }
            
             public static void exponenciacao(){
                Scanner scan = new Scanner(System.in);

                
                System.out.println("Digite o primeiro número: ");
                int num1 = scan.nextInt();
                System.out.println("Digite o segundo número: ");
                int num2 = scan.nextInt();
                
                double resultado =  Math.pow(num1, num2);
                
                System.out.println(String.format("O resultado da Potenciação entre %d e %d = %.1f", num1, num2,resultado));
                
            }
}

