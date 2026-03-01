package com.mycompany.textileproductmanagement;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class DashboardPage extends JPanel {

    private JLabel statusBar;

    public DashboardPage(JLabel statusBar) {

        this.statusBar = statusBar;

        setLayout(new GridLayout(1,3,30,30));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(50,50,50,50));

        add(createCard("Total Products", getTotalProducts()));
        add(createCard("Total Stock", getTotalStock()));
        add(createCard("Low Stock (<10)", getLowStock()));

        statusBar.setText(" Dashboard Loaded");
    }

    private JPanel createCard(String title, int value){

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(236,240,241));
        card.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel lblTitle = new JLabel(title, SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI",Font.BOLD,18));

        JLabel lblValue = new JLabel(String.valueOf(value), SwingConstants.CENTER);
        lblValue.setFont(new Font("Segoe UI",Font.BOLD,32));
        lblValue.setForeground(new Color(0,168,255));

        card.add(lblTitle,BorderLayout.NORTH);
        card.add(lblValue,BorderLayout.CENTER);

        return card;
    }

    private int getTotalProducts(){
        try(Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM products")){
            rs.next();
            return rs.getInt(1);
        }catch(Exception e){
            return 0;
        }
    }

    private int getTotalStock(){
        try(Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT COALESCE(SUM(stock),0) FROM products")){
            rs.next();
            return rs.getInt(1);
        }catch(Exception e){
            return 0;
        }
    }

    private int getLowStock(){
        try(Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM products WHERE stock < 10")){
            rs.next();
            return rs.getInt(1);
        }catch(Exception e){
            return 0;
        }
    }
}