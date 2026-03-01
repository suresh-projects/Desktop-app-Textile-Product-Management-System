package com.mycompany.textileproductmanagement;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class StockAvailability extends JPanel {

    private JLabel statusBar;
    private JTextField txtId;
    private JLabel lblPrice, lblStock;

    public StockAvailability(JLabel statusBar) {

        this.statusBar = statusBar;

        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15,15,15,15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("Stock Availability");
        lblTitle.setFont(new Font("Segoe UI",Font.BOLD,20));

        txtId = new JTextField(15);
        JButton btnSearch = new JButton("Search");

        lblPrice = new JLabel("Price: ");
        lblStock = new JLabel("Stock: ");

        gbc.gridx=0; gbc.gridy=0; gbc.gridwidth=2;
        add(lblTitle,gbc);

        gbc.gridy++;
        add(new JLabel("Enter Product ID:"),gbc);

        gbc.gridy++;
        add(txtId,gbc);

        gbc.gridy++;
        btnSearch.setBackground(new Color(0,168,255));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFocusPainted(false);
        add(btnSearch,gbc);

        gbc.gridy++;
        add(lblPrice,gbc);

        gbc.gridy++;
        add(lblStock,gbc);

        btnSearch.addActionListener(e -> searchProduct());

        statusBar.setText(" Stock Page Loaded");
    }

    private void searchProduct(){

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(
                    "SELECT price, stock FROM products WHERE id=?")){

            pst.setString(1, txtId.getText());
            ResultSet rs = pst.executeQuery();

            if(rs.next()){
                lblPrice.setText("Price: " + rs.getDouble("price"));
                lblStock.setText("Stock: " + rs.getInt("stock"));
                statusBar.setText(" Product Found");
            }else{
                lblPrice.setText("Price: ");
                lblStock.setText("Stock: ");
                statusBar.setText(" Product Not Found");
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}