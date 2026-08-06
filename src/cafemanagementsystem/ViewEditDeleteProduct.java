package cafemanagementsystem;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import service.DatabaseConnection;


public class ViewEditDeleteProduct extends javax.swing.JFrame {

    private Connection con = DatabaseConnection.getConnection();
    private Statement stmt = null;
    private ResultSet rs = null;
    private DefaultTableModel model = null;
    private int rows = 0;
    
    public ViewEditDeleteProduct() {
        initComponents();
        setExtendedState(MAXIMIZED_BOTH);
        model = (DefaultTableModel)product_table.getModel();
        clearTable();
        setRecordsToTable();
    }
       
    private void clearTable(){
        model.setRowCount(0);
    }
    
    private void setRecordsToTable(){
        try{
            String query = "select * from product";
            stmt = con.createStatement();
            rs = stmt.executeQuery(query);
            while(rs.next()){
                Object[] obj = {rs.getString("id"), rs.getString("name"), rs.getString("category"), rs.getString("price")};
                model.addRow(obj);
            }
        }
        catch(SQLException s){
            JOptionPane.showMessageDialog(null, s);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        product_table = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        id_label = new javax.swing.JLabel();
        name_txt = new javax.swing.JTextField();
        price_txt = new javax.swing.JTextField();
        update_btn = new javax.swing.JButton();
        delete_btn = new javax.swing.JButton();
        clear_btn = new javax.swing.JButton();
        back_btn = new javax.swing.JButton();
        category_txt = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1920, 1080));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setMaximumSize(new java.awt.Dimension(1920, 1080));
        jPanel1.setMinimumSize(new java.awt.Dimension(1920, 1080));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/view edit delete product.png"))); // NOI18N
        jLabel1.setText("View, Edit & Delete Product");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 42, -1, -1));

        product_table.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        product_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Name", "Category", "Price"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class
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
        product_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                product_tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(product_table);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 160, 596, 658));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel2.setText("ID:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(236, 274, 64, -1));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel3.setText("Name:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(236, 341, -1, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel4.setText("Price:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(236, 490, 98, -1));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel5.setText("Category:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(236, 408, -1, -1));

        id_label.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        id_label.setText("00");
        jPanel1.add(id_label, new org.netbeans.lib.awtextra.AbsoluteConstraints(426, 274, 124, -1));

        name_txt.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jPanel1.add(name_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 340, 376, -1));

        price_txt.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jPanel1.add(price_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(426, 487, 376, -1));

        update_btn.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        update_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/save.png"))); // NOI18N
        update_btn.setText("Update");
        update_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                update_btnActionPerformed(evt);
            }
        });
        jPanel1.add(update_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(236, 600, -1, -1));

        delete_btn.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        delete_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/delete.png"))); // NOI18N
        delete_btn.setText("Delete");
        delete_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delete_btnActionPerformed(evt);
            }
        });
        jPanel1.add(delete_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 600, -1, -1));

        clear_btn.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        clear_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/clear.png"))); // NOI18N
        clear_btn.setText("Clear");
        clear_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clear_btnActionPerformed(evt);
            }
        });
        jPanel1.add(clear_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(557, 600, -1, -1));

        back_btn.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        back_btn.setText("Back");
        back_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                back_btnActionPerformed(evt);
            }
        });
        jPanel1.add(back_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(703, 600, -1, -1));

        category_txt.setEditable(false);
        category_txt.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jPanel1.add(category_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 410, 376, -1));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fullpagebackgound.jpg"))); // NOI18N
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void product_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_product_tableMouseClicked
        int index = product_table.getSelectedRow();
//        category_combo.addItem("Cake");
//        category_combo.addItem("Soft Drink");
//        category_combo.addItem("Coffee");
//        category_combo.addItem("Chinese");
//        category_combo.addItem("Tea");
//        category_combo.addItem("Soup");
//        category_combo.addItem("Snacks");
        id_label.setText(model.getValueAt(index, 0).toString());
        name_txt.setText(model.getValueAt(index, 1).toString());
        category_txt.setText(model.getValueAt(index, 2).toString());
        price_txt.setText(model.getValueAt(index, 3).toString());
    }//GEN-LAST:event_product_tableMouseClicked

    private void back_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_back_btnActionPerformed
        dispose();
    }//GEN-LAST:event_back_btnActionPerformed

    private void clear_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clear_btnActionPerformed
        id_label.setText("");
        name_txt.setText("");
        category_txt.setText("");
        price_txt.setText("");
        clearTable();
        setRecordsToTable();
    }//GEN-LAST:event_clear_btnActionPerformed

    private void update_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_update_btnActionPerformed
        if(id_label.getText().equals("00")){
            JOptionPane.showMessageDialog(null, "Select Product from Table!");
        }
        else if(name_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Enter Product Name!");
        }
        else if(price_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Enter Price of Product!");
        }
        else{
            try{
                String query = "update product set name = '"+ name_txt.getText() +"', category = '"+ category_txt.getText() +"', price = '"+ price_txt.getText() +"' where id = '"+ id_label.getText() +"'";  
                stmt = con.createStatement();
                rows = stmt.executeUpdate(query);
                if(rows != 0){
                    JOptionPane.showMessageDialog(null, "Product Update Successfully!");
                    clearTable();
                    setRecordsToTable();
                }
            }
            catch(SQLException s){
                JOptionPane.showMessageDialog(null, s);
            }
        }
    }//GEN-LAST:event_update_btnActionPerformed

    private void delete_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delete_btnActionPerformed
        if(id_label.getText().equals("00")){
            JOptionPane.showMessageDialog(null, "Select Product from Table!");
        }
        else if(name_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Enter Product Name!");
        }
        else if(price_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Enter Price of Product!");
        }
        else{
            int yn = JOptionPane.showConfirmDialog(null, "Do you want to Delete "+ name_txt.getText() +" Product!", "Select", JOptionPane.YES_NO_OPTION);
            if(yn == 0){
                try{
                    String query = "delete from product where id = '"+ id_label.getText() +"'";  
                    stmt = con.createStatement();
                    rows = stmt.executeUpdate(query);
                    if(rows != 0){
                        JOptionPane.showMessageDialog(null, "Product Deleted Successfully!");
                        clearTable();
                        setRecordsToTable();
                    }
                }
                catch(SQLException s){
                    JOptionPane.showMessageDialog(null, s);
                }
            }
        }
    }//GEN-LAST:event_delete_btnActionPerformed

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(ViewEditDeleteProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ViewEditDeleteProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ViewEditDeleteProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ViewEditDeleteProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ViewEditDeleteProduct().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton back_btn;
    private javax.swing.JTextField category_txt;
    private javax.swing.JButton clear_btn;
    private javax.swing.JButton delete_btn;
    private javax.swing.JLabel id_label;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField name_txt;
    private javax.swing.JTextField price_txt;
    private javax.swing.JTable product_table;
    private javax.swing.JButton update_btn;
    // End of variables declaration//GEN-END:variables
}
