package projeto_estoque_vendas;
public class Produto {
    private final int id; private final String nome; private final double preco; private final int quantidadeEstoque;
    public Produto(int id,String nome,double preco,int quantidade){this.id=id;this.nome=nome;this.preco=preco;this.quantidadeEstoque=quantidade;}
    public int getId(){return id;} public String getNome(){return nome;} public double getPreco(){return preco;} public int getQuantidadeEstoque(){return quantidadeEstoque;}
    @Override public String toString(){return nome+" (estoque: "+quantidadeEstoque+")";}
}
