package com.mycompany.textileproductmanagement;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class TextileProductManagement extends JPanel {

    private JTextField txtId, txtName, txtCategory, txtPrice, txtStock;
    private DefaultTableModel model;
    private JTable table;
    private JLabel statusBar;

    public TextileProductManagement(JLabel statusBar) {

        this.statusBar = statusBar;

        setLayout(new BorderLayout(15,15));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        // ================= FORM PANEL =================
        JPanel formPanel = new JPanel(new GridLayout(5,2,15,15));
        formPanel.setBorder(BorderFactory.createTitledBorder("Product Details"));
        formPanel.setBackground(Color.WHITE);

        txtId = new JTextField();
        txtName = new JTextField();
        txtCategory = new JTextField();
        txtPrice = new JTextField();
        txtStock = new JTextField();

        formPanel.add(new JLabel("Product ID"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Product Name"));
        formPanel.add(txtName);
        formPanel.add(new JLabel("Category"));
        formPanel.add(txtCategory);
        formPanel.add(new JLabel("Price"));
        formPanel.add(txtPrice);
        formPanel.add(new JLabel("Stock"));
        formPanel.add(txtStock);

        // ================= BUTTON PANEL =================
        JPanel buttonPanel = new JPanel(new GridLayout(1,3,15,15));
        buttonPanel.setBackground(Color.WHITE);

        JButton btnAdd = new JButton("Add");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");

        btnAdd.setBackground(new Color(46,204,113));
        btnDelete.setBackground(new Color(231,76,60));
        btnClear.setBackground(new Color(127,140,141));

        btnAdd.setForeground(Color.WHITE);
        btnDelete.setForeground(Color.WHITE);
        btnClear.setForeground(Color.WHITE);

        btnAdd.setFocusPainted(false);
        btnDelete.setFocusPainted(false);
        btnClear.setFocusPainted(false);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        // ================= TOP CONTAINER =================
        JPanel topContainer = new JPanel(new BorderLayout(10,10));
        topContainer.setBackground(Color.WHITE);
        topContainer.add(formPanel, BorderLayout.CENTER);
        topContainer.add(buttonPanel, BorderLayout.SOUTH);

        // ================= TABLE =================
        model = new DefaultTableModel(
                new String[]{"ID","Name","Category","Price","Stock"},0);

        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI",Font.PLAIN,14));

        JTableHeader header = table.getTableHeader();
        header.setBackground(new Color(0,168,255));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI",Font.BOLD,14));

        JScrollPane scrollPane = new JScrollPane(table);

        // ================= ADD COMPONENTS =================
        add(topContainer, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        loadProducts();

        // ================= BUTTON ACTIONS =================
        btnAdd.addActionListener(e -> addProduct());
        btnDelete.addActionListener(e -> deleteProduct());
        btnClear.addActionListener(e -> clearFields());

        // ================= ROW CLICK FILL =================
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if(row >= 0){
                txtId.setText(model.getValueAt(row,0).toString());
                txtName.setText(model.getValueAt(row,1).toString());
                txtCategory.setText(model.getValueAt(row,2).toString());
                txtPrice.setText(model.getValueAt(row,3).toString());
                txtStock.setText(model.getValueAt(row,4).toString());
            }
        });
    }

    // ================= LOAD PRODUCTS =================
    private void loadProducts(){
        model.setRowCount(0);

        try(Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM products")){

            while(rs.next()){
                model.addRow(new Object[]{
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("stock")
                });
            }

            statusBar.setText(" Products Loaded");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // ================= ADD PRODUCT =================
    private void addProduct(){

        if(txtId.getText().isEmpty() || txtName.getText().isEmpty()){
            JOptionPane.showMessageDialog(this,"ID and Name required");
            return;
        }

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(
                    "INSERT INTO products VALUES (?,?,?,?,?)")){

            pst.setString(1, txtId.getText());
            pst.setString(2, txtName.getText());
            pst.setString(3, txtCategory.getText());
            pst.setDouble(4, Double.parseDouble(txtPrice.getText()));
            pst.setInt(5, Integer.parseInt(txtStock.getText()));

            pst.executeUpdate();

            loadProducts();
            clearFields();
            statusBar.setText(" Product Added Successfully");

        }catch(Exception e){
            JOptionPane.showMessageDialog(this,"Error: "+e.getMessage());
        }
    }

    // ================= DELETE PRODUCT =================
    private void deleteProduct(){

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete this product?",
                "Confirm",
                JOptionPane.YES_NO_OPTION);

        if(confirm != JOptionPane.YES_OPTION) return;

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(
                    "DELETE FROM products WHERE id=?")){

            pst.setString(1, txtId.getText());
            pst.executeUpdate();

            loadProducts();
            clearFields();
            statusBar.setText(" Product Deleted");

        }catch(Exception e){
            JOptionPane.showMessageDialog(this,"Error: "+e.getMessage());
        }
    }

    // ================= CLEAR FIELDS =================
    private void clearFields(){
        txtId.setText("");
        txtName.setText("");
        txtCategory.setText("");
        txtPrice.setText("");
        txtStock.setText("");
    }
}