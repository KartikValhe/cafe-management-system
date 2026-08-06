package cafemanagementsystem;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import service.DatabaseConnection;

public class ManageCategory extends javax.swing.JFrame {

    private Connection con = DatabaseConnection.getConnection();
    private Statement stmt = null;
    private ResultSet rs = null;
    private int rows = 0;
    private DefaultTableModel model;
    private String id = null;
    private String name = null; 
   
    public ManageCategory() {
        initComponents();
        setLocationRelativeTo(null);
        setRecordsToTable();
    }

    public void clearTable(){
        model = (DefaultTableModel)categorylist_table.getModel();
        model.setRowCount(0);
    }
    
    public void setRecordsToTable(){
        try{
            String query = "select * from category";
            stmt = con.createStatement();
            rs = stmt.executeQuery(query);
            while(rs.next()){
                id = rs.getString("id");
                name = rs.getString("name");
                Object[] obj = {id, name};
                model = (DefaultTableModel)categorylist_table.getModel();
                model.addRow(obj);
            }
        }
        catch(SQLException s){
            JOptionPane.showMessageDialog(null, s);
        }
    }
    
    public void deleteCategory(int id){
        try{
            rows = 0;
            String query = "delete from category where id = '"+ id +"'";
            stmt = con.createStatement();
            rows = stmt.executeUpdate(query);
            if(rows != 0){
                clearTable();
                setRecordsToTable();
                JOptionPane.showMessageDialog(null, "Category Deleted Successfully!");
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
        categorylist_table = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        categoryname_txt = new javax.swing.JTextField();
        save_btn = new javax.swing.JButton();
        back_btn = new javax.swing.JButton();
        save_btn1 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(782, 566));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/category.png"))); // NOI18N
        jLabel1.setText("Manage Category");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 23, -1, -1));

        categorylist_table.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        categorylist_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Category"
            }
        ));
        categorylist_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                categorylist_tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(categorylist_table);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 150, 375, 294));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel2.setText("View Category");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(499, 107, -1, -1));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setText("* Click on row to Delete category");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(408, 468, -1, 34));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel4.setText("Add New Category");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(106, 227, -1, 30));

        categoryname_txt.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jPanel1.add(categoryname_txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(29, 283, 350, 38));

        save_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        save_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/save.png"))); // NOI18N
        save_btn.setText("Save");
        save_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                save_btnActionPerformed(evt);
            }
        });
        jPanel1.add(save_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, -1, -1));

        back_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        back_btn.setText("Back");
        back_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                back_btnActionPerformed(evt);
            }
        });
        jPanel1.add(back_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 360, 86, -1));

        save_btn1.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        save_btn1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/clear.png"))); // NOI18N
        save_btn1.setText("Clear");
        save_btn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                save_btn1ActionPerformed(evt);
            }
        });
        jPanel1.add(save_btn1, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 360, -1, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/smallpagebackground.jpg"))); // NOI18N
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 782, 566));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 782, 566));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void save_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_save_btnActionPerformed
        if(categoryname_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Enter Category Name!");
        }
        else{
            try{
                rows = 0;
                String query = "insert into category (name) values ('"+ categoryname_txt.getText() +"')";
                stmt = con.createStatement();
                rows = stmt.executeUpdate(query);
                if(rows != 0){                    
                    JOptionPane.showMessageDialog(null, "Category Added Successfully!");
                    categoryname_txt.setText("");
                    clearTable();
                    setRecordsToTable();
                }
            }
            catch(SQLException s){
                JOptionPane.showMessageDialog(null, s);
            }
        }
    }//GEN-LAST:event_save_btnActionPerformed

    private void categorylist_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_categorylist_tableMouseClicked
        int index = categorylist_table.getSelectedRow();
        TableModel model = categorylist_table.getModel();
        int id = Integer.parseInt(model.getValueAt(index, 0).toString());
        String name = model.getValueAt(index, 1).toString();
        int yn = JOptionPane.showConfirmDialog(null, "Do you want to Delete "+ name +" Category!", "Select", JOptionPane.YES_NO_OPTION);
        if(yn == 0){
            deleteCategory(id);
        }
    }//GEN-LAST:event_categorylist_tableMouseClicked

    private void back_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_back_btnActionPerformed
        dispose();
    }//GEN-LAST:event_back_btnActionPerformed

    private void save_btn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_save_btn1ActionPerformed
        categoryname_txt.setText("");
    }//GEN-LAST:event_save_btn1ActionPerformed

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
            java.util.logging.Logger.getLogger(ManageCategory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ManageCategory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ManageCategory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ManageCategory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ManageCategory().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton back_btn;
    private javax.swing.JTable categorylist_table;
    private javax.swing.JTextField categoryname_txt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton save_btn;
    private javax.swing.JButton save_btn1;
    // End of variables declaration//GEN-END:variables
}
