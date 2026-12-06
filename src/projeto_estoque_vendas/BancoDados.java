package projeto_estoque_vendas;

import java.sql.*;
import java.util.*;

/** Camada de acesso ao MySQL. Todas as operacoes usam PreparedStatement. */
public final class BancoDados {
    private BancoDados() { }
    public static Usuario autenticar(String email,String senha) throws SQLException {
        String sql="SELECT * FROM usuarios WHERE LOWER(email)=LOWER(?) AND senha=?";
        try(Connection c=Conexao.obterConexao();PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,email);p.setString(2,senha);try(ResultSet r=p.executeQuery()){
                if(r.next())return usuario(r); return null;
            }
        }
    }
    private static Usuario usuario(ResultSet r)throws SQLException{return new Usuario(r.getInt("id"),r.getString("nome"),r.getString("email"),r.getString("senha"),r.getString("nivel"),r.getBoolean("permissao_produtos"),r.getBoolean("permissao_clientes"),r.getBoolean("permissao_vendas"),r.getBoolean("permissao_usuarios"));}
    public static List<Usuario> usuarios()throws SQLException{
        List<Usuario> l=new ArrayList<>();try(Connection c=Conexao.obterConexao();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM usuarios ORDER BY id")){while(r.next())l.add(usuario(r));}return l;
    }
    public static void inserirUsuario(String nome,String email,String senha,String nivel,boolean pr,boolean cl,boolean ve,boolean us)throws SQLException{
        String q="INSERT INTO usuarios(nome,email,senha,nivel,permissao_produtos,permissao_clientes,permissao_vendas,permissao_usuarios) VALUES(?,?,?,?,?,?,?,?)";
        try(Connection c=Conexao.obterConexao();PreparedStatement p=c.prepareStatement(q)){p.setString(1,nome);p.setString(2,email);p.setString(3,senha);p.setString(4,nivel);p.setBoolean(5,pr);p.setBoolean(6,cl);p.setBoolean(7,ve);p.setBoolean(8,us);p.executeUpdate();}
    }
    public static void excluirUsuario(int id)throws SQLException{try(Connection c=Conexao.obterConexao();PreparedStatement p=c.prepareStatement("DELETE FROM usuarios WHERE id=?")){p.setInt(1,id);p.executeUpdate();}}
    public static List<Cliente> clientes()throws SQLException{List<Cliente> l=new ArrayList<>();try(Connection c=Conexao.obterConexao();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM clientes ORDER BY nome")){while(r.next())l.add(new Cliente(r.getInt("id"),r.getString("nome"),r.getString("cpf"),r.getString("telefone")));}return l;}
    public static void inserirCliente(String n,String cpf,String tel)throws SQLException{try(Connection c=Conexao.obterConexao();PreparedStatement p=c.prepareStatement("INSERT INTO clientes(nome,cpf,telefone) VALUES(?,?,?)")){p.setString(1,n);p.setString(2,cpf);p.setString(3,tel);p.executeUpdate();}}
    public static void excluirCliente(int id)throws SQLException{try(Connection c=Conexao.obterConexao();PreparedStatement p=c.prepareStatement("DELETE FROM clientes WHERE id=?")){p.setInt(1,id);p.executeUpdate();}}
    public static List<Produto> produtos()throws SQLException{List<Produto> l=new ArrayList<>();try(Connection c=Conexao.obterConexao();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM produtos ORDER BY nome")){while(r.next())l.add(new Produto(r.getInt("id"),r.getString("nome"),r.getDouble("preco"),r.getInt("quantidade_estoque")));}return l;}
    public static void inserirProduto(String n,double preco,int qtd)throws SQLException{try(Connection c=Conexao.obterConexao();PreparedStatement p=c.prepareStatement("INSERT INTO produtos(nome,preco,quantidade_estoque) VALUES(?,?,?)")){p.setString(1,n);p.setDouble(2,preco);p.setInt(3,qtd);p.executeUpdate();}}
    public static void excluirProduto(int id)throws SQLException{try(Connection c=Conexao.obterConexao();PreparedStatement p=c.prepareStatement("DELETE FROM produtos WHERE id=?")){p.setInt(1,id);p.executeUpdate();}}
    public static void registrarVenda(int clienteId,int usuarioId,List<ItemVenda> itens)throws SQLException{
        String vendaSql="INSERT INTO vendas(cliente_id,usuario_id,valor_total) VALUES(?,?,?)";
        String itemSql="INSERT INTO itens_venda(venda_id,produto_id,quantidade,preco_unitario,subtotal) VALUES(?,?,?,?,?)";
        String estoqueSql="UPDATE produtos SET quantidade_estoque=quantidade_estoque-? WHERE id=? AND quantidade_estoque>=?";
        double total=itens.stream().mapToDouble(ItemVenda::getSubtotal).sum();
        try(Connection c=Conexao.obterConexao()){
            c.setAutoCommit(false);
            try(PreparedStatement pv=c.prepareStatement(vendaSql,Statement.RETURN_GENERATED_KEYS)){
                pv.setInt(1,clienteId);pv.setInt(2,usuarioId);pv.setDouble(3,total);pv.executeUpdate();int vendaId;
                try(ResultSet keys=pv.getGeneratedKeys()){if(!keys.next())throw new SQLException("Nao foi possivel obter o numero da venda.");vendaId=keys.getInt(1);}
                try(PreparedStatement pi=c.prepareStatement(itemSql);PreparedStatement pe=c.prepareStatement(estoqueSql)){
                    for(ItemVenda it:itens){pi.setInt(1,vendaId);pi.setInt(2,it.getProduto().getId());pi.setInt(3,it.getQuantidade());pi.setDouble(4,it.getProduto().getPreco());pi.setDouble(5,it.getSubtotal());pi.addBatch();pe.setInt(1,it.getQuantidade());pe.setInt(2,it.getProduto().getId());pe.setInt(3,it.getQuantidade());pe.addBatch();}
                    pi.executeBatch();int[] atualizados=pe.executeBatch();for(int n:atualizados)if(n==0)throw new SQLException("Estoque insuficiente para um dos produtos.");
                }
                c.commit();
            }catch(SQLException ex){c.rollback();throw ex;}finally{c.setAutoCommit(true);}
        }
    }
}
