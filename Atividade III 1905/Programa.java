public class Programa {
    public static void main(String[] args) {
    
        Produto p1 = new Produto("Teclado", 150, 10);
        Produto p2 = new Produto("Mouse", 100, 20);
        Produto p3 = new Produto("Monitor", 500, 5);

        System.out.println("Produto: " + p1.getNome());
        System.out.println("Preço: " + p1.getPreco());

        System.out.println("Produto: " + p2.getNome());
        System.out.println("Preço: " + p2.getPreco());

        System.out.println("Produto: " + p1.getNome());
        System.out.println("Preço: " + p2.getPreco());

        System.out.println("Valor em Estoque do Teclado: R$" + p1.calcularValorEstoque());
        
        System.out.println("Total de produtos: " + Produto.getTotalProdutos());

        //Como não coloquei validação de erros no Produto.java, provavelmente quebra o código
        p2.setPreco(-50.00);
    }
}
