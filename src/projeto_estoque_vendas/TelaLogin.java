package projeto_estoque_vendas;
import javax.swing.*;import java.awt.*;import java.sql.SQLException;
public class TelaLogin extends JFrame{
 private JTextField email=new JTextField("admin@sistema.com");private JPasswordField senha=new JPasswordField();
 public TelaLogin(){setTitle("Acesso ao Sistema de Estoque e Vendas");setSize(390,220);setResizable(false);setDefaultCloseOperation(EXIT_ON_CLOSE);setLocationRelativeTo(null);setLayout(new BorderLayout(10,10));
 JPanel f=new JPanel(new GridLayout(2,2,8,8));f.setBorder(BorderFactory.createEmptyBorder(25,20,15,20));f.add(new JLabel("E-mail:"));f.add(email);f.add(new JLabel("Senha:"));f.add(senha);add(f,BorderLayout.CENTER);
 JPanel b=new JPanel();JButton entrar=new JButton("Entrar"),sair=new JButton("Sair");b.add(entrar);b.add(sair);add(b,BorderLayout.SOUTH);entrar.addActionListener(e->logar());sair.addActionListener(e->System.exit(0));getRootPane().setDefaultButton(entrar);}
 private void logar(){try{Usuario u=BancoDados.autenticar(email.getText().trim(),new String(senha.getPassword()));if(u==null){JOptionPane.showMessageDialog(this,"E-mail ou senha incorretos.","Acesso negado",JOptionPane.ERROR_MESSAGE);return;}new TelaPrincipal(u).setVisible(true);dispose();}catch(SQLException ex){Erro.mostrar(this,ex);}}
}
