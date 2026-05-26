public class Produto {
    
    private String nome;
    private double preco;
    private int quantidade;

    private static int totalProdutos = 0;

    public Produto(String nome, double preco, int quantidade){
        totalProdutos++;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco(){
        return preco;
    }

    public int getQuantidade(){
        return quantidade;
    }

    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setQuantidade(int quantidade){
        this.quantidade = quantidade;
    }

    public double calcularValor(){
        return this.preco * this.quantidade;
    }

    public static int getTotalProdutos() {
        return totalProdutos;
    }
 }
