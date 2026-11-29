import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.math.BigDecimal;

public class TelaAdicionar extends JFrame {
    public TelaAdicionar(ModeloPedido modelo) {
        JLabel produtoLabel = new JLabel("Nome do produto");
        JTextField produtoField = new JTextField();
        JLabel quantidadeLabel = new JLabel("Quantidade");
        JTextField quantidadeField = new JTextField();

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(2, 2));
        centerPanel.add(produtoLabel);
        centerPanel.add(produtoField);
        centerPanel.add(quantidadeLabel);
        centerPanel.add(quantidadeField);

        JButton adicionarButton = new JButton("Adicionar");

        JPanel southPanel = new JPanel();
        southPanel.add(adicionarButton);

        JPanel borderPanel = new JPanel(new BorderLayout());
        borderPanel.add(centerPanel, BorderLayout.CENTER);
        borderPanel.add(southPanel, BorderLayout.SOUTH);
        add(borderPanel);

        adicionarButton.addActionListener(_ -> {

            try {
                String nome = produtoField.getText();
                int quantidade = Integer.parseInt(quantidadeField.getText());

                if (quantidade <= 0) {
                    JOptionPane.showMessageDialog(null, "Quantidade inválida!");
                    return;
                }

                Connection conexao = Conexao.conectar();
                PreparedStatement stmt = conexao.prepareStatement("SELECT NOME, PRECO FROM PRODUTO WHERE LOWER(NOME) = LOWER(?)");
                stmt.setString(1, nome);
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    BigDecimal preco = rs.getBigDecimal("PRECO");
                    modelo.adicionarProduto(rs.getString("NOME"),quantidade,preco);

                    JOptionPane.showMessageDialog(null, "Produto adicionado!");
                } else {
                    JOptionPane.showMessageDialog(null, "Produto não encontrado!");
                }

                rs.close();
                stmt.close();
                conexao.close();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Digite uma quantidade válida!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
            }
        });

        setTitle("PIZZANDO - Adicionar");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);
    }
}