package projeto_estoque_vendas;
import java.util.List;
public class Venda {
    private final int id; private final Cliente cliente; private final Usuario usuario; private final List<ItemVenda> itens; private final double valorTotal;
    public Venda(int id,Cliente cliente,Usuario usuario,List<ItemVenda> itens,double total){this.id=id;this.cliente=cliente;this.usuario=usuario;this.itens=itens;this.valorTotal=total;}
    public int getId(){return id;} public Cliente getCliente(){return cliente;} public Usuario getUsuario(){return usuario;} public List<ItemVenda> getItens(){return itens;} public double getValorTotal(){return valorTotal;}
}
