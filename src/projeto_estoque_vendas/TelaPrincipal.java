package projeto_estoque_vendas;
import javax.swing.*;import java.awt.*;
public class TelaPrincipal extends JFrame{
 private final Usuario usuario;
 public TelaPrincipal(Usuario u){usuario=u;setTitle("Sistema de Estoque e Vendas");setSize(780,480);setDefaultCloseOperation(EXIT_ON_CLOSE);setLocationRelativeTo(null);setLayout(new BorderLayout());
 JMenuBar bar=new JMenuBar();JMenu cad=new JMenu("Cadastros"),op=new JMenu("Operacoes"),sis=new JMenu("Sistema");JMenuItem mp=new JMenuItem("Produtos / Estoque"),mc=new JMenuItem("Clientes"),mu=new JMenuItem("Usuarios / Permissoes"),mv=new JMenuItem("Registrar venda"),sair=new JMenuItem("Sair / trocar usuario");cad.add(mp);cad.add(mc);cad.addSeparator();cad.add(mu);op.add(mv);sis.add(sair);bar.add(cad);bar.add(op);bar.add(sis);setJMenuBar(bar);
 JPanel centro=new JPanel(new GridLayout(1,3,15,15));centro.setBorder(BorderFactory.createEmptyBorder(65,35,65,35));JButton bp=new JButton("Produtos e Estoque"),bc=new JButton("Clientes"),bv=new JButton("Frente de Caixa / Vendas");centro.add(bp);centro.add(bc);centro.add(bv);add(centro,BorderLayout.CENTER);add(new JLabel("  Usuario: "+u.getNome()+" | Perfil: "+u.getNivel()),BorderLayout.SOUTH);
 bp.addActionListener(e->new TelaCadastroProduto().setVisible(true));mp.addActionListener(e->bp.doClick());bc.addActionListener(e->new TelaCadastroCliente().setVisible(true));mc.addActionListener(e->bc.doClick());bv.addActionListener(e->new TelaVenda(usuario).setVisible(true));mv.addActionListener(e->bv.doClick());mu.addActionListener(e->new TelaCadastroUsuario(usuario).setVisible(true));
 bp.setEnabled(u.podeAcessarProdutos());mp.setEnabled(u.podeAcessarProdutos());bc.setEnabled(u.podeAcessarClientes());mc.setEnabled(u.podeAcessarClientes());bv.setEnabled(u.podeAcessarVendas());mv.setEnabled(u.podeAcessarVendas());mu.setEnabled(u.podeAcessarUsuarios());sair.addActionListener(e->{new TelaLogin().setVisible(true);dispose();});}
}
