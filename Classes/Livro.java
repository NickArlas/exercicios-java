public class Livro {
    private String titulo;
    private String autor;
    private int anoDePublicaçao;
    private double preço;
    private int quantidadeDePaginas;

    // Construtor
    public Livro(String titulo, String autor, int anoDePublicaçao, double preço, int quantidadeDePaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoDePublicaçao = anoDePublicaçao;
        this.preço = preço;
        this.quantidadeDePaginas = quantidadeDePaginas;
    }
    
    
    public Livro(String titulo, String autor, int anoDePublicaçao,  int quantidadeDePaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoDePublicaçao = anoDePublicaçao;
        this.preço = 0.0;
        this.quantidadeDePaginas = quantidadeDePaginas;
    }
    
    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoDePublicaçao = 0;
        this.preço = 0.0;
        this.quantidadeDePaginas = 0;
    }
    
    
    

   
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnoDePublicaçao() {
        return anoDePublicaçao;
    }

    public double getPreço() {
        return preço;
    }
    
    public int getQuantidadeDePaginas() {
        return quantidadeDePaginas;
    }
    
    

    // Setters
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
    
    public void setAnoDePublicaçao(int anoDePublicaçao) {
        this.anoDePublicaçao = anoDePublicaçao;
    }
    

    public void setPreço(double preço) {
        this.preço = preço;
    }

    public void setQuantidadeDePaginas(int quantidadeDePaginas) {
        this.quantidadeDePaginas = quantidadeDePaginas;
    }

    public double calcularPrecoPorPagina() {
        return preço / quantidadeDePaginas;
    }
    
    
    public String toString() {
		return "Titulo: "+titulo+" | Autor: "+autor+" | Ano de publicação: "+anoDePublicaçao+" | Preço: "+preço+ " | Quantidade De Paginas: " + quantidadeDePaginas;
	}
    

    public void imprimeInfo() {
        System.out.println("----- Informações do Livro -----");
        System.out.println( "Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Ano de publicação: "+ anoDePublicaçao);
        System.out.println("Preço: " + preço);
        System.out.println("Quantidade De Paginas: " + quantidadeDePaginas);
        System.out.printf("Preço por página: %.2f\n", calcularPrecoPorPagina());
        System.out.println("--------------------------------");
    }
}
