package com.mycompany.textileproductmanagement;

import javax.swing.*;
import java.awt.*;

public class WelcomePage extends JFrame {

    private JPanel contentPanel;
    private JLabel statusBar;

    public WelcomePage() {

        setTitle("Mini Textile Product Management System");
        setSize(1200,700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== HEADER =====
        JPanel header = new JPanel();
        header.setBackground(new Color(15,32,80));
        header.setPreferredSize(new Dimension(1200,80));

        JLabel title = new JLabel("Mini Textile Product Management System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI",Font.BOLD,28));

        header.add(title);

        // ===== SIDEBAR =====
        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(44,62,80));
        sidebar.setPreferredSize(new Dimension(250,700));
        sidebar.setLayout(new BoxLayout(sidebar,BoxLayout.Y_AXIS));

        JButton btnDashboard = sidebarButton("Dashboard");
        JButton btnProduct = sidebarButton("Product Management");
        JButton btnStock = sidebarButton("Stock Availability");
        JButton btnLogout = sidebarButton("Logout");
        JButton btnExit = sidebarButton("Exit");

        sidebar.add(Box.createRigidArea(new Dimension(0,30)));
        sidebar.add(btnDashboard);
        sidebar.add(Box.createRigidArea(new Dimension(0,20)));
        sidebar.add(btnProduct);
        sidebar.add(Box.createRigidArea(new Dimension(0,20)));
        sidebar.add(btnStock);
        sidebar.add(Box.createRigidArea(new Dimension(0,20)));
        sidebar.add(btnLogout);
        sidebar.add(Box.createRigidArea(new Dimension(0,20)));
        sidebar.add(btnExit);

        // ===== CONTENT PANEL =====
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);

        // ===== STATUS BAR =====
        statusBar = new JLabel(" Ready");
        statusBar.setPreferredSize(new Dimension(1200,30));
        statusBar.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        // ===== BUTTON ACTIONS =====
        btnDashboard.addActionListener(e -> switchPanel(new DashboardPage(statusBar)));
        btnProduct.addActionListener(e -> switchPanel(new TextileProductManagement(statusBar)));
        btnStock.addActionListener(e -> switchPanel(new StockAvailability(statusBar)));

        btnLogout.addActionListener(e -> {
            new LoginPage().setVisible(true);
            dispose();
        });

        btnExit.addActionListener(e -> System.exit(0));

        // Default Page
        switchPanel(new DashboardPage(statusBar));

        add(header,BorderLayout.NORTH);
        add(sidebar,BorderLayout.WEST);
        add(contentPanel,BorderLayout.CENTER);
        add(statusBar,BorderLayout.SOUTH);
    }

    private JButton sidebarButton(String text){
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(200,45));
        btn.setBackground(new Color(0,168,255));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setFont(new Font("Segoe UI",Font.BOLD,14));

        btn.addMouseListener(new java.awt.event.MouseAdapter(){
            public void mouseEntered(java.awt.event.MouseEvent evt){
                btn.setBackground(new Color(0,140,220));
            }
            public void mouseExited(java.awt.event.MouseEvent evt){
                btn.setBackground(new Color(0,168,255));
            }
        });

        return btn;
    }

    private void switchPanel(JPanel panel){
        contentPanel.removeAll();
        contentPanel.add(panel);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
}