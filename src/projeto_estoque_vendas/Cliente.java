package projeto_estoque_vendas;
public class Cliente {
    private final int id; private final String nome, cpf, telefone;
    public Cliente(int id,String nome,String cpf,String telefone){this.id=id;this.nome=nome;this.cpf=cpf;this.telefone=telefone;}
    public int getId(){return id;} public String getNome(){return nome;} public String getCpf(){return cpf;} public String getTelefone(){return telefone;}
    @Override public String toString(){return nome+" - "+cpf;}
}
