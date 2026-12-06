package projeto_estoque_vendas;

public class Usuario {
    private final int id;
    private final String nome, email, senha, nivel;
    private final boolean permissaoProdutos, permissaoClientes, permissaoVendas, permissaoUsuarios;

    public Usuario(int id, String nome, String email, String senha, String nivel,
            boolean produtos, boolean clientes, boolean vendas, boolean usuarios) {
        this.id=id; this.nome=nome; this.email=email; this.senha=senha; this.nivel=nivel;
        this.permissaoProdutos=produtos; this.permissaoClientes=clientes;
        this.permissaoVendas=vendas; this.permissaoUsuarios=usuarios;
    }
    public int getId(){return id;} public String getNome(){return nome;} public String getEmail(){return email;}
    public String getSenha(){return senha;} public String getNivel(){return nivel;}
    public boolean podeAcessarProdutos(){return permissaoProdutos;} public boolean podeAcessarClientes(){return permissaoClientes;}
    public boolean podeAcessarVendas(){return permissaoVendas;} public boolean podeAcessarUsuarios(){return permissaoUsuarios;}
}
