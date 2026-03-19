public class Principal {
    public static void main(String[] args) {
        // Cria a banca com capacidade para 10 churros
        BancaDeChurros banca = new BancaDeChurros(10);

        // Cria churros
        Churros c1 = new Churros("Doce de Leite", 6.0);
        Churros c2 = new Churros("Chocolate", 7.0);
        Churros c3 = new Churros("Nutella", 8.0);
        Churros c4 = new Churros("Chocolate", 7.0);

        // Insere churros no estoque
        banca.insereChurro(c1);
        banca.insereChurro(c2);
        banca.insereChurro(c3);
        banca.insereChurro(c4);

        // Imprime estoque
        banca.imprimeChurros();

        // Verifica quantos churros de chocolate tem
        System.out.println("Quantidade de churros de Chocolate: " + banca.estoqueChurros("Chocolate"));

        // Valor total do estoque
        System.out.println("Valor total do estoque: R$ " + banca.valorTotal());

        // Vende um churro de Nutella
        banca.vendeChurros("Nutella");

        // Tenta vender um churro que não existe
        banca.vendeChurros("Morango");

        // Imprime estoque atualizado
        banca.imprimeChurros();
    }
}
