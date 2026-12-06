package projeto_estoque_vendas;
import javax.swing.*;import java.awt.*;import java.sql.SQLException;
final class Erro{private Erro(){}static void mostrar(Component pai,SQLException e){JOptionPane.showMessageDialog(pai,"Ocorreu um erro no banco de dados:\n"+e.getMessage(),"Erro",JOptionPane.ERROR_MESSAGE);}}
