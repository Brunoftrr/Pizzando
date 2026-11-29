import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class TelaProdutos extends JFrame {
    public TelaProdutos() {
        // Tabela

        JTable tabela = new JTable();
        ArrayList<Object[]> produtos = new ArrayList<>();

        try { // Conecta com o banco e pega as info dos produtos
            Connection conexao = Conexao.conectar();
            Statement stmt = conexao.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT IDPRODUTO, NOME, PRECO FROM PRODUTO");

            while (rs.next()) {
                produtos.add(new Object[]{rs.getInt("IDPRODUTO"), rs.getString("NOME"), rs.getBigDecimal("PRECO")});
            }

            rs.close();
            stmt.close();
            conexao.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
        }

        // INTERFACE

        ModeloProdutos modelo = new ModeloProdutos(produtos);
        tabela.setModel(modelo);

        add(new JScrollPane(tabela));

        // CONFIG

        setTitle("PIZZANDO - Produtos");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);
    }
}