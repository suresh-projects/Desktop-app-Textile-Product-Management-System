package com.mycompany.textileproductmanagement;
import javax.swing.*;
import java.awt.*;
public class LoginPage extends JFrame {
    public LoginPage() {
        setTitle("Login - Textile Products Management System");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        // ===== LEFT PANEL =====
        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setBackground(new Color(15,32,80));
        leftPanel.setPreferredSize(new Dimension(600,700));
        JLabel title = new JLabel("Textile Products Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(Color.WHITE);
        leftPanel.add(title);
        // ===== RIGHT PANEL =====
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(new Color(236,240,241));
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(400,420));
        card.setBackground(Color.WHITE);
        card.setLayout(new GridBagLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200,200,200)),
                BorderFactory.createEmptyBorder(40,40,40,40)
        ));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15,0,15,0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.weightx = 1;
        JLabel loginLabel = new JLabel("Login", SwingConstants.CENTER);
        loginLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        gbc.gridy = 0;
        card.add(loginLabel, gbc);

        JTextField txtUser = new JTextField();
        txtUser.setPreferredSize(new Dimension(300,40));
        gbc.gridy = 1;
        card.add(txtUser, gbc);

        JPasswordField txtPass = new JPasswordField();
        txtPass.setPreferredSize(new Dimension(300,40));
        gbc.gridy = 2;
        card.add(txtPass, gbc);

        JButton btnLogin = new JButton("Login");
        btnLogin.setPreferredSize(new Dimension(300,45));
        btnLogin.setBackground(new Color(0,168,255));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 15));
        gbc.gridy = 3;
        card.add(btnLogin, gbc);

        btnLogin.addActionListener(e -> {
            if(txtUser.getText().equals("admin") &&
               new String(txtPass.getPassword()).equals("admin")) {

                new WelcomePage().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,"Invalid Credentials");
            }
        });
        rightPanel.add(card);
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new LoginPage().setVisible(true));
    }
}