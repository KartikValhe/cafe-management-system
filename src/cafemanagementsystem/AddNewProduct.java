package cafemanagementsystem;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import service.DatabaseConnection;


public class AddNewProduct extends javax.swing.JFrame {

    private Connection con = DatabaseConnection.getConnection();
    private Statement stmt = null;
    private ResultSet rs = null;
    private int rows = 0;
    
    public AddNewProduct() {
        initComponents();
        setLocationRelativeTo(null);
        getCategories();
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
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        productname_txt = new javax.swing.JTextField();
        category_combobox = new javax.swing.JComboBox<>();
        price_txt = new javax.swing.JTextField();
        save_btn = new javax.swing.JButton();
        clear_btn = new javax.swing.JButton();
        back_btn = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(782, 566));
        setMinimumSize(new java.awt.Dimension(782, 566));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 22)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/new product.png"))); // NOI18N
        jLabel1.setText("New Product");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(21, 38, -1, -1));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel2.setText("Enter Product Name:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(93, 154, -1, 25));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setText("Select Category:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(135, 218, -1, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel4.setText("Enter Price:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(176, 281, -1, -1));

        productname_txt.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jPanel1.add(productname_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(347, 152, 286, -1));

        category_combobox.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        category_combobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Category:" }));
        jPanel1.add(category_combobox, new org.netbeans.lib.awtextra.AbsoluteConstraints(347, 215, 286, -1));

        price_txt.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jPanel1.add(price_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(347, 278, 286, -1));

        save_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        save_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/save.png"))); // NOI18N
        save_btn.setText("Save");
        save_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                save_btnActionPerformed(evt);
            }
        });
        jPanel1.add(save_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 370, -1, -1));

        clear_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        clear_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/clear.png"))); // NOI18N
        clear_btn.setText("Clear");
        clear_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clear_btnActionPerformed(evt);
            }
        });
        jPanel1.add(clear_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 370, -1, -1));

        back_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        back_btn.setText("Back");
        back_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                back_btnActionPerformed(evt);
            }
        });
        jPanel1.add(back_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 370, -1, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/smallpagebackground.jpg"))); // NOI18N
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void back_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_back_btnActionPerformed
        dispose();
    }//GEN-LAST:event_back_btnActionPerformed

    private void clear_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clear_btnActionPerformed
        productname_txt.setText("");
        category_combobox.setSelectedItem("Select Category:");
        price_txt.setText("");
    }//GEN-LAST:event_clear_btnActionPerformed

    private void save_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_save_btnActionPerformed
        if(productname_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Please Enter Product Name!");
        }
        else if(category_combobox.getSelectedItem().toString().equals("Select Category:")){
            JOptionPane.showMessageDialog(null, "Please Select Category!");
        }
        else if(price_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Please Enter Product Price!");
        }
        else{
            try{
                String query = "insert into product(name, category, price) values('"+ productname_txt.getText() +"', '"+ category_combobox.getSelectedItem().toString() +"', '"+ price_txt.getText() +"')";
                stmt = con.createStatement();
                rows = stmt.executeUpdate(query);
                if(rows != 0){
                    JOptionPane.showMessageDialog(null, "Product Added Successfully!");
                    productname_txt.setText("");
                    category_combobox.setSelectedItem("Select Category:");
                    price_txt.setText("");
                }
            }
            catch(SQLException s){
                JOptionPane.showMessageDialog(null, s);
            }
        }
    }//GEN-LAST:event_save_btnActionPerformed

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
            java.util.logging.Logger.getLogger(AddNewProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AddNewProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AddNewProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AddNewProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AddNewProduct().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton back_btn;
    private javax.swing.JComboBox<String> category_combobox;
    private javax.swing.JButton clear_btn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField price_txt;
    private javax.swing.JTextField productname_txt;
    private javax.swing.JButton save_btn;
    // End of variables declaration//GEN-END:variables
}
