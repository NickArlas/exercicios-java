public class BancaDeChurros {
    private Churros[] estoque;

    // Construtor: define o tamanho do array
    public BancaDeChurros(int capacidade) {
        estoque = new Churros[capacidade];
    }

    // Conta quantos churros de determinado sabor existem
    public int estoqueChurros(String sabor) {
        int count = 0;
        for (Churros c : estoque) {
            if (c != null && c.getSabor().equalsIgnoreCase(sabor)) {
                count++;
            }
        }
        return count;
    }

    // Insere churro no primeiro espaço livre
    public boolean insereChurro(Churros c) {
        for (int i = 0; i < estoque.length; i++) {
            if (estoque[i] == null) {
                estoque[i] = c;
                return true;
            }
        }
        return false; // cheio
    }

    // Retorna valor total do estoque
    public double valorTotal() {
        double soma = 0;
        for (Churros c : estoque) {
            if (c != null) {
                soma += c.getPreco();
            }
        }
        return soma;
    }

    // Vende churro de determinado sabor
    public boolean vendeChurros(String sabor) {
        for (int i = 0; i < estoque.length; i++) {
            if (estoque[i] != null && estoque[i].getSabor().equalsIgnoreCase(sabor)) {
                System.out.println("Venda realizada! Valor: R$ " + estoque[i].getPreco());
                estoque[i] = null;
                return true;
            }
        }
        System.out.println("Não há churros de sabor " + sabor + " no estoque!");
        return false;
    }

    // Imprime todos os churros do estoque
    public void imprimeChurros() {
        System.out.println("Estoque de churros:");
        for (Churros c : estoque) {
            if (c != null) {
                System.out.println(c);
            }
        }
    }
}
