package projeto_estoque_vendas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Conexao {
    // Ajuste usuario e senha conforme a instalacao local do MySQL.
    private static final String URL = "jdbc:mysql://localhost:3306/projeto_estoque_vendas?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USUARIO = "root";
    private static final String SENHA = "392817";

    private Conexao() { }

    public static Connection obterConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    public static boolean testarConexao() {
        try (Connection c = obterConexao()) { return c != null && !c.isClosed(); }
        catch (SQLException e) { return false; }
    }
}
