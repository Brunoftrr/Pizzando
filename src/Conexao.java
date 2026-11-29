import java.sql.*;

public class Conexao {
    public static Connection conectar() throws Exception {
        return DriverManager.getConnection("jdbc:postgresql://localhost:5432/Pizzando","postgres","postgres");
    }

    public static ResultSet realizarConsulta(String sql) throws Exception {
        Connection conexao = conectar();
        Statement stmt = conexao.createStatement();
        return stmt.executeQuery(sql);
    }
}