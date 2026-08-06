package cafemanagementsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import service.DatabaseConnection;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;

public class PlaceOrder extends javax.swing.JFrame {

    private Connection con = DatabaseConnection.getConnection();
    private Statement stmt = null;
    private ResultSet rs = null;
    private String email = null;
    private int bill_id = 0;
    private int rows = 0;
    private int productprice = 0;
    private int total_bill_price = 0;
    private int product_value = 0;
    private int total = 0;
    private int status = 0;
    private int grand_total = 0;
//    private int t = 0;
    private DefaultTableModel product_table_model = null;
    private DefaultTableModel bill_table_model = null;

    public PlaceOrder() {
        initComponents();
        setExtendedState(MAXIMIZED_BOTH);
        email = LoginPage.email;
        email_txt.setText(email);
        billid_label.setText("" + getId());    
        getCategories();
        product_table_model = (DefaultTableModel) productname_table.getModel();
        bill_table_model = (DefaultTableModel) bill_table.getModel();
        JFormattedTextField tf = ((JSpinner.DefaultEditor) quantity_spinner.getEditor()).getTextField();
        tf.setEnabled(false);
    }

    private int getId() {
        bill_id = 0;  
        try {
            String query = "SELECT MAX(bill_id) FROM bill";
            stmt = con.createStatement();
            rs = stmt.executeQuery(query);
            if (rs.next()) {
                bill_id = rs.getInt(1);
                bill_id = bill_id + 1; 
            }
            rs.close();
            return bill_id;
        } catch (SQLException s) {
            JOptionPane.showMessageDialog(null, s);
        }
        return 0;
    }
    
    private int getProductsByCategory(String category) {
        if (product_table_model == null) {
            return 0;
        }

        try {
            String query = "SELECT * FROM product WHERE category = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, category);
            rs = pstmt.executeQuery();
            product_table_model.setRowCount(0);

            while (rs.next()) {
                String productName = rs.getString("name");
                if (productName != null) {
                    Object[] obj = { productName }; 
                    product_table_model.addRow(obj);
                }
            }
        } catch (SQLException s) {
            JOptionPane.showMessageDialog(null, "Database Error: " + s.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Unexpected Error: " + e.getMessage());
        }
        return 0;
    }

    private void getCategories() {
        try {
            
            String query = "select * from category";
            stmt = con.createStatement();
            rs = stmt.executeQuery(query);
            while(rs.next()) {
                String category = rs.getString("name");
                category_combobox.addItem(category);
            }
            
        } catch (SQLException s) {
            JOptionPane.showMessageDialog(null, s);
        }
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        billid_label = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        name_txt = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        mobilenumber_txt = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        email_txt = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        category_combobox = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        productname_table = new javax.swing.JTable();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        productname_txt = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        total_txt = new javax.swing.JTextField();
        price_txt = new javax.swing.JTextField();
        addtocart_btn = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        bill_table = new javax.swing.JTable();
        generatebill_btn = new javax.swing.JButton();
        close_btn = new javax.swing.JButton();
        quantity_spinner = new javax.swing.JSpinner();
        jLabel14 = new javax.swing.JLabel();
        totalbill_label = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1920, 1080));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(153, 255, 153));
        jPanel1.setMaximumSize(new java.awt.Dimension(1920, 1080));
        jPanel1.setMinimumSize(new java.awt.Dimension(1920, 1080));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/place order.png"))); // NOI18N
        jLabel1.setText("Place Order");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(21, 24, -1, -1));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Bill ID:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 130, -1, -1));

        billid_label.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        billid_label.setForeground(new java.awt.Color(255, 255, 255));
        billid_label.setText("00");
        jPanel1.add(billid_label, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 130, -1, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Customer Details:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 190, -1, -1));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Name:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 260, -1, -1));

        name_txt.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jPanel1.add(name_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 320, 285, -1));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Mobile Number:");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 400, -1, -1));

        mobilenumber_txt.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jPanel1.add(mobilenumber_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 460, 285, -1));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Email:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 530, -1, -1));

        email_txt.setEditable(false);
        email_txt.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jPanel1.add(email_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 590, 340, -1));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Category:");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 260, -1, 30));

        category_combobox.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        category_combobox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                category_comboboxActionPerformed(evt);
            }
        });
        jPanel1.add(category_combobox, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 320, 285, 30));

        productname_table.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        productname_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Name"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        productname_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                productname_tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(productname_table);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 430, 427, -1));

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Product Name:");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(1130, 130, -1, -1));

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Quantity:");
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(1130, 260, -1, -1));

        productname_txt.setEditable(false);
        productname_txt.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jPanel1.add(productname_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(1130, 190, 285, -1));

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Price:");
        jPanel1.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(1590, 130, -1, -1));

        jLabel13.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Total:");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(1590, 260, -1, -1));

        total_txt.setEditable(false);
        total_txt.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jPanel1.add(total_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(1590, 320, 285, -1));

        price_txt.setEditable(false);
        price_txt.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jPanel1.add(price_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(1590, 190, 285, -1));

        addtocart_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        addtocart_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/add to cart.png"))); // NOI18N
        addtocart_btn.setText("Add to Cart");
        addtocart_btn.setEnabled(false);
        addtocart_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addtocart_btnActionPerformed(evt);
            }
        });
        jPanel1.add(addtocart_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(1620, 380, -1, -1));

        bill_table.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        bill_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Name", "Price", "Quantity", "Total"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        bill_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bill_tableMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(bill_table);

        jPanel1.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1130, 430, 705, 474));

        generatebill_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        generatebill_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/place order.png"))); // NOI18N
        generatebill_btn.setText(" Generate Bill & Print");
        generatebill_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                generatebill_btnActionPerformed(evt);
            }
        });
        jPanel1.add(generatebill_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(1440, 980, -1, -1));

        close_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        close_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/close.png"))); // NOI18N
        close_btn.setText("Close");
        close_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                close_btnActionPerformed(evt);
            }
        });
        jPanel1.add(close_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(1750, 980, -1, -1));

        quantity_spinner.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        quantity_spinner.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                quantity_spinnerStateChanged(evt);
            }
        });
        jPanel1.add(quantity_spinner, new org.netbeans.lib.awtextra.AbsoluteConstraints(1130, 320, 285, -1));

        jLabel14.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Total Rs.:");
        jPanel1.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(1160, 990, -1, -1));

        totalbill_label.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        totalbill_label.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(totalbill_label, new org.netbeans.lib.awtextra.AbsoluteConstraints(1290, 980, 76, 39));

        jLabel16.setBackground(new java.awt.Color(255, 255, 255));
        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/cafe1_resized.jpg"))); // NOI18N
        jPanel1.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1944, 1093));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void close_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_close_btnActionPerformed
        dispose();
    }//GEN-LAST:event_close_btnActionPerformed

    private void category_comboboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_category_comboboxActionPerformed
        String category = category_combobox.getSelectedItem().toString();
        getProductsByCategory(category);
    }//GEN-LAST:event_category_comboboxActionPerformed

    private void addtocart_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addtocart_btnActionPerformed
//        if(name_txt.getText().equals("")){
//            JOptionPane.showMessageDialog(null, "Enter Name!");
//        }
//        else if(mobilenumber_txt.getText().equals("")){
//            JOptionPane.showMessageDialog(null, "Enter Mobile Number!");
//        }
//        else{
////            product_value = Integer.parseInt(total_txt.getText());
//            Object [] obj = {productname_txt.getText(), price_txt.getText(), quantity_spinner.getValue().toString(), total_txt.getText()};
//            bill_table_model.addRow(obj);
//            total_bill_price = Integer.parseInt(total_txt.getText()) + t;
//            totalbill_label.setText(""+total_bill_price);
//        }

        if(name_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Enter Name!");
        }
        else if(mobilenumber_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Enter Mobile Number!");
        }
        else{
            if(status == 0){
                Object [] obj = {productname_txt.getText(), price_txt.getText(), quantity_spinner.getValue().toString(), total_txt.getText()};
                bill_table_model.addRow(obj);

                total_bill_price = Integer.parseInt(total_txt.getText()) + total_bill_price;
                totalbill_label.setText(""+total_bill_price);
            }
            else{
                Object [] obj = {productname_txt.getText(), price_txt.getText(), quantity_spinner.getValue().toString(), total_txt.getText()};
                bill_table_model.addRow(obj);

                total_bill_price = Integer.parseInt(total_txt.getText()) + grand_total;
                totalbill_label.setText(""+total_bill_price);

            }
        }
    }//GEN-LAST:event_addtocart_btnActionPerformed

    private void productname_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_productname_tableMouseClicked
        int index = productname_table.getSelectedRow();
        TableModel model = productname_table.getModel();
        try{
            String query = "select * from product where name = '"+ model.getValueAt(index, 0).toString() +"'";
            stmt = con.createStatement();
            rs = stmt.executeQuery(query);
            if(rs.next()){
                productname_txt.setText(rs.getString("name"));
                price_txt.setText(rs.getString("price"));
                total_txt.setText(rs.getString("price"));
                quantity_spinner.setValue(1);
                productprice = Integer.parseInt(rs.getString("price"));
                quantity_spinner.setEnabled(true);
                addtocart_btn.setEnabled(true); 
                int totaltxt = Integer.parseInt(price_txt.getText()) * 1;
                total_txt.setText(""+totaltxt);
            }
            
        }
        catch(SQLException s){
            JOptionPane.showMessageDialog(null, s);
        }
    }//GEN-LAST:event_productname_tableMouseClicked

    private void quantity_spinnerStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_quantity_spinnerStateChanged
        int quantity = (Integer) quantity_spinner.getValue();
        if(quantity <= 1){
            quantity_spinner.setValue(1);
            quantity = 1;
        }
        total_txt.setText(""+(productprice * quantity));
    }//GEN-LAST:event_quantity_spinnerStateChanged

    private void generatebill_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_generatebill_btnActionPerformed
        if(totalbill_label.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Add Product in Cart!");
        }
        else{
            try{
                rows = 0;
                String query = "insert into bill (name, email, total_bill) values('"+ name_txt.getText() +"', '"+ email_txt.getText() +"', '"+ totalbill_label.getText() +"')";
                stmt = con.createStatement();
                stmt.executeUpdate(query);
            }
            catch(SQLException s){
                JOptionPane.showMessageDialog(null, s);
            }

            String path = "D:\\Cafe Bills\\";

            Document doc = new Document();
            try{
                PdfWriter.getInstance(doc, new FileOutputStream(path + "" + bill_id + ".pdf"));
                doc.open();
                Paragraph cafename = new Paragraph("                                                              Cafe Management System\n");
                doc.add(cafename);
                Paragraph startline = new Paragraph("*******************************************************************************************************");
                doc.add(startline);
                Paragraph p3 = new Paragraph("\tBill Id: " + bill_id + "\nCustomer Name: " + name_txt.getText() + "\nTotal Paid: " + totalbill_label.getText());
                doc.add(p3);
                doc.add(startline);
                PdfPTable tb1 = new PdfPTable(4);
                tb1.addCell("Name: ");
                tb1.addCell("Price: ");
                tb1.addCell("Quantity: ");
                tb1.addCell("Total: ");
                for(int i = 0; i < bill_table.getRowCount(); i++){
                    tb1.addCell((String) bill_table.getValueAt(i, 0));
                    tb1.addCell((String) bill_table.getValueAt(i, 1));
                    tb1.addCell((String) bill_table.getValueAt(i, 2));
                    tb1.addCell((String) bill_table.getValueAt(i, 3));
                }
                doc.add(tb1);
                doc.add(startline);
                Paragraph thanksmsg = new Paragraph("Thank you, Please visit Again!");
                doc.add(thanksmsg);
                OpenPDF.openById(String.valueOf(bill_id));
            }
            catch(Exception e){
                JOptionPane.showMessageDialog(null, e);
                System.out.println("PDF Error!");
            }
            doc.close();
            setVisible(false);
            new PlaceOrder().setVisible(true);
        }
    }//GEN-LAST:event_generatebill_btnActionPerformed

    private void bill_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bill_tableMouseClicked
//        int index = bill_table.getSelectedRow();
//        int no = JOptionPane.showConfirmDialog(null, "Do you want to remove this product?", "Select", JOptionPane.YES_NO_OPTION);
//        if(no == 0){
//            TableModel model = bill_table.getModel();
////            String total =  model.getValueAt(index, 3).toString();
////            product_value = 0;
//            product_value = Integer.parseInt(model.getValueAt(index, 3).toString());
//            
////            int grand_total = Integer.parseInt(totalbill_label.getText()) - product_value;
//            
////            totalbill_label.setText(""+grand_total);
//
////            int a = Integer.parseInt(model.getValueAt(index, 3).toString());
//            int b = Integer.parseInt(totalbill_label.getText());
//            t = b - product_value;
//            totalbill_label.setText(""+t);
//            ((DefaultTableModel) bill_table.getModel()).removeRow(index);
//        }

        int index = bill_table.getSelectedRow();
        int no = JOptionPane.showConfirmDialog(null, "Do you want to remove this product?", "Select", JOptionPane.YES_NO_OPTION);
        if(no == 0){
            status = 1;
            TableModel model = bill_table.getModel();
            total =  Integer.parseInt(model.getValueAt(index, 3).toString());
            grand_total = Integer.parseInt(totalbill_label.getText()) - total;
            totalbill_label.setText(""+grand_total);
            ((DefaultTableModel) bill_table.getModel()).removeRow(index);
            total = 0;
        }
        
    }//GEN-LAST:event_bill_tableMouseClicked

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(PlaceOrder.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PlaceOrder.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PlaceOrder.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PlaceOrder.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PlaceOrder().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addtocart_btn;
    private javax.swing.JTable bill_table;
    private javax.swing.JLabel billid_label;
    private javax.swing.JComboBox<String> category_combobox;
    private javax.swing.JButton close_btn;
    private javax.swing.JTextField email_txt;
    private javax.swing.JButton generatebill_btn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField mobilenumber_txt;
    private javax.swing.JTextField name_txt;
    private javax.swing.JTextField price_txt;
    private javax.swing.JTable productname_table;
    private javax.swing.JTextField productname_txt;
    private javax.swing.JSpinner quantity_spinner;
    private javax.swing.JTextField total_txt;
    private javax.swing.JLabel totalbill_label;
    // End of variables declaration//GEN-END:variables
}
