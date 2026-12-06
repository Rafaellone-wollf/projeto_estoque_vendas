package projeto_estoque_vendas;
public class ItemVenda {
    private final Produto produto; private final int quantidade; private final double subtotal;
    public ItemVenda(Produto produto,int quantidade,double subtotal){this.produto=produto;this.quantidade=quantidade;this.subtotal=subtotal;}
    public Produto getProduto(){return produto;} public int getQuantidade(){return quantidade;} public double getSubtotal(){return subtotal;}
}
