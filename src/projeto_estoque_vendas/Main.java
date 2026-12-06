package projeto_estoque_vendas;
import javax.swing.*;
public class Main {
    public static void main(String[] args){
        try{UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());}catch(Exception ignored){}
        SwingUtilities.invokeLater(()->{
            if(!Conexao.testarConexao()){
                JOptionPane.showMessageDialog(null,"Nao foi possivel conectar ao MySQL. Confira o servidor, o banco e as credenciais em Conexao.java.","Falha de conexao",JOptionPane.ERROR_MESSAGE);return;
            }
            new TelaLogin().setVisible(true);
        });
    }
}
