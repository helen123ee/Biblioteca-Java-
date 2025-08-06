
public class Livro {

    private String titulo;
    private String autor;
    private int anoPublicacao;
    private double preco;
    private boolean disponivel;

    public Livro(String titulo, String autor, int anoPublicacao, double preco) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.preco = preco;
        this.disponivel = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public void emprestar() {
        this.disponivel = false;
    }

    public void devolver() {
        this.disponivel = true;
    }

    public int obterIdade(int anoAtual) {
        return anoAtual - this.anoPublicacao;
    }

    public void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            double desconto = this.preco * (percentual / 100);
            this.preco -= desconto;
        }
    }

    public String toString() {
        return "Título: " + titulo + ", Autor: " + autor + ", Ano: " + anoPublicacao +
               ", Preço: R$" + preco + ", Disponível: " + (disponivel ? "Sim" : "Não");
    }
}

public class Biblioteca {

    private Livro[] livros;
    private int quantidadeLivros;

    public Biblioteca() {
        livros = new Livro[10];
        quantidadeLivros = 0;
    }

    public void adicionarLivro(Livro livro) {
        if (quantidadeLivros < livros.length) {
            livros[quantidadeLivros] = livro;
            quantidadeLivros++;
        } else {
            System.out.println("Capacidade máxima de livros atingida!");
        }
    }

    public Livro buscarLivroPorTitulo(String titulo) {
        for (int i = 0; i < quantidadeLivros; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                return livros[i];
            }
        }
        return null;
    }

    public void listarLivrosDisponiveis() {
        System.out.println("Livros disponíveis:");
        for (int i = 0; i < quantidadeLivros; i++) {
            if (livros[i].isDisponivel()) {
                System.out.println(livros[i]);
            }
        }
    }

    public double calcularValorTotal() {
        double total = 0.0;
        for (int i = 0; i < quantidadeLivros; i++) {
            total += livros[i].getPreco();
        }
        return total;
    }
}
