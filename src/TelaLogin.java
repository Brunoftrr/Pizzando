import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class TelaLogin extends JFrame {
    public TelaLogin() {
        // INTERFACE

        JLabel emailLabel = new JLabel("Email");
        JLabel senhaLabel = new JLabel("Senha");
        JTextField emailField = new JTextField();
        JTextField senhaField = new JTextField();

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(4,1));
        centerPanel.add(emailLabel);
        centerPanel.add(emailField);
        centerPanel.add(senhaLabel);
        centerPanel.add(senhaField);

        JButton cadastrarButton = new JButton("Cadastrar");
        JButton entrarButton = new JButton("Entrar");

        JPanel southPanel = new JPanel();
        southPanel.setLayout(new GridLayout(1,2));
        southPanel.add(cadastrarButton);
        southPanel.add(entrarButton);

        JPanel borderPanel = new JPanel();
        borderPanel.setLayout(new BorderLayout());
        borderPanel.add(centerPanel, BorderLayout.CENTER);
        borderPanel.add(southPanel, BorderLayout.SOUTH);
        add(borderPanel);

        //  ACTION LISTNERS

        cadastrarButton.addActionListener(_ -> {
            try { // Aqui eu usei a função do plsql
                ResultSet rs = Conexao.realizarConsulta("SELECT cadastrar_usuario('"+ emailField.getText() +"','"+ senhaField.getText() +"')");
                if (rs.next()) {JOptionPane.showMessageDialog(null, "Usuário cadastrado!");}
                rs.close();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        });

        entrarButton.addActionListener(_ -> {
            try {
                ResultSet rs = Conexao.realizarConsulta("SELECT * FROM USUARIO WHERE EMAIL = '" + emailField.getText() + "' AND SENHA = '" + senhaField.getText() + "'");

                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "Usuário encontrado!");
                    dispose();
                    new TelaPrincipal(emailField.getText()); // passa o email pra proxima tela
                } else {
                    JOptionPane.showMessageDialog(null, "Usuário não encontrado!");
                }

                rs.close();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        });

        // CONFIG

        setTitle("PIZZANDO - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(300,250);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}