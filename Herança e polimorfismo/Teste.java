import java.util.Scanner;

public class Teste {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Data data1 = new Data(19, 5, 2011);
        Competicao correrCansa = new Competicao("Correr cansa", data1);

        System.out.println("---- Informações da competição ----");
        System.out.println("Nome: " + correrCansa.getNome());
        correrCansa.imprimeData();
        System.out.println("-----------------------------------\n");

        Nadador cielo = new Nadador("Cielo", 23, "borboleta");

        System.out.println("---- Informações do Nadador ----");
        cielo.imprimeInfo();
        System.out.println("--------------------------------\n");

        Corredor pedro = new Corredor("Pedro", 91, 68, correrCansa);

        pedro.getCompeticao().getData().mes = 2;

        System.out.println("Nova data da competição do Pedro:");
        pedro.getCompeticao().imprimeData();
        System.out.println();

        Data data2 = new Data(1, 1, 2012);
        Competicao saoSilvestre = new Competicao("São Silvestre", data2);

        Corredor augusto = new Corredor("Augusto", 100, 70, saoSilvestre);

        System.out.println("---- Informações do Corredor (Augusto) ----");
        augusto.imprimeInfo();
        System.out.println("-------------------------------------------\n");

        Atleta a;

        System.out.println("Digite 1 para criar um Nadador ou 2 para criar um Corredor:");
        int opcao = teclado.nextInt();
        teclado.nextLine();

        if (opcao == 1) {
            System.out.print("Digite o nome do Nadador: ");
            String nome = teclado.nextLine();

            System.out.print("Digite a idade: ");
            int idade = teclado.nextInt();
            teclado.nextLine();

            System.out.print("Digite a categoria: ");
            String categoria = teclado.nextLine();

            a = new Nadador(nome, idade, categoria);

            System.out.println("Atleta criado: Nadador.\n");

        } else {
            System.out.print("Digite o nome do Corredor: ");
            String nome = teclado.nextLine();

            System.out.print("Digite a idade: ");
            int idade = teclado.nextInt();

            System.out.print("Digite o peso: ");
            double peso = teclado.nextDouble();

            System.out.println("Criando a competição para este corredor...");
            System.out.print("Digite o dia da competição: ");
            int dia = teclado.nextInt();

            System.out.print("Digite o mês: ");
            int mes = teclado.nextInt();

            System.out.print("Digite o ano: ");
            int ano = teclado.nextInt();

            Data d = new Data(dia, mes, ano);
            Competicao comp = new Competicao("Competição digitada", d);

            a = new Corredor(nome, idade, peso, comp);

            System.out.println("Atleta criado: Corredor.\n");
        }

        InformacoesAtletas info = new InformacoesAtletas();

        info.imprimeExclusivosAtleta(a);
        info.imprimeInformacoesAtleta(a);

        if (a instanceof Nadador) {
            Nadador n = (Nadador) a;
            n.setCategoria("livre");
            System.out.println("Categoria do nadador alterada para 'livre'.");
        } else {
            Corredor c = (Corredor) a;
            c.setPeso(89);
            System.out.println("Peso do corredor alterado para 89.");
        }

        teclado.close();
    }
}