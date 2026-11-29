import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {
    public TelaPrincipal(String email) {
        // Table

        ModeloPedido modelo = new ModeloPedido();
        JTable tabela = new JTable(modelo);

        // INTERFACE

        JButton produtosButton = new JButton("Produtos");
        JButton adicionarButton = new JButton("Adicionar");
        JButton entregarButton = new JButton("Entregar");

        JPanel southPanel = new JPanel();
        southPanel.setLayout(new GridLayout(1, 2));
        southPanel.add(produtosButton);
        southPanel.add(adicionarButton);
        southPanel.add(entregarButton);

        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);

        // ACTION LISTNERS

        produtosButton.addActionListener(_ -> new TelaProdutos());
        adicionarButton.addActionListener(_ -> new TelaAdicionar(modelo));
        entregarButton.addActionListener(_ -> new TelaEntregar(modelo, email));

        // CONFIG

        setTitle("PIZZANDO - Tela Principal");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 450);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}