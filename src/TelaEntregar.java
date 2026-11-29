import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class TelaEntregar extends JFrame {
    public TelaEntregar(ModeloPedido modelo, String email) {
        // Interface

        JLabel enderecoLabel = new JLabel("Endereço");
        JTextField enderecoField = new JTextField();
        JLabel totalLabel = new JLabel("Total: R$ " + modelo.calcularTotal()); // pega a soma dos totais do "carrinho"

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(4, 1));
        centerPanel.add(enderecoLabel);
        centerPanel.add(enderecoField);
        centerPanel.add(totalLabel);

        JButton entregar = createEntregar(modelo, email, enderecoField);

        JPanel borderPanel = new JPanel();
        borderPanel.setLayout(new BorderLayout());
        borderPanel.add(entregar, BorderLayout.SOUTH);
        borderPanel.add(centerPanel, BorderLayout.CENTER);

        add(borderPanel);

        // CONFIG

        setTitle("PIZZANDO - Entregar");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    // não sei

    private JButton createEntregar(ModeloPedido modelo, String email, JTextField enderecoField) { // APERTEI UM BOTÃO SEM QUERER E FICOU ASSIM
        JButton entregar = new JButton("Entregar");

        entregar.addActionListener(_ -> {
            String endereco = enderecoField.getText();

            if (endereco.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Digite seu endereço!");
                return;
            }

            try {
                Connection conexao = Conexao.conectar();
                String sql = "INSERT INTO PEDIDOS (EMAIL, ENDERECO, TOTAL) VALUES (?, ?, ?)";
                PreparedStatement stmt = conexao.prepareStatement(sql);

                stmt.setString(1, email);
                stmt.setString(2, endereco);
                stmt.setBigDecimal(3, modelo.calcularTotal());

                stmt.executeUpdate();
                stmt.close();
                conexao.close();

                JOptionPane.showMessageDialog(null, "Pedido realizado!");

                dispose();

            } catch (Exception erro) {
                JOptionPane.showMessageDialog(null,"Erro ao realizar pedido: " + erro.getMessage());
            }
        });
        return entregar;
    }
}