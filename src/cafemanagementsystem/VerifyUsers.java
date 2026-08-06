package cafemanagementsystem;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import service.DatabaseConnection;

public class VerifyUsers extends javax.swing.JFrame {

    private Connection con = DatabaseConnection.getConnection();
    private Statement stmt = null;
    private ResultSet rs = null;
    private DefaultTableModel table_model = null;
    private int rows = 0;
    
    public VerifyUsers() {
        initComponents();
        setExtendedState(MAXIMIZED_BOTH);
        table_model = (DefaultTableModel) users_table.getModel();
        clearTable();
        setRecordsToTable();
    }

    private void clearTable(){
        table_model.setRowCount(0);
    }
    
    private void setRecordsToTable(){
        try{
            String query = "select * from user";
            stmt = con.createStatement();
            rs = stmt.executeQuery(query);
            while(rs.next()){
                Object [] obj = {rs.getString("id"), rs.getString("name"), rs.getString("email"), rs.getString("mobilenumber"), rs.getString("address"), rs.getString("securityquestion"), rs.getString("status")};
                table_model.addRow(obj);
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
        jLabel2 = new javax.swing.JLabel();
        txt = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        users_table = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        back_btn = new javax.swing.JButton();
        delete_btn = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 22)); // NOI18N
        jLabel1.setText("Search");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 100, -1, 47));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/verify users.png"))); // NOI18N
        jLabel2.setText("Verify Users");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, -1));

        txt.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        txt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtKeyReleased(evt);
            }
        });
        jPanel1.add(txt, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 100, 427, 47));

        users_table.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        users_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "Email", "Mobile Number", "Address", "Security Question", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        users_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                users_tableMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(users_table);

        jPanel1.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 170, 1730, 790));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 48)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("*Click on Row to Change Status");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 990, 880, 70));

        back_btn.setFont(new java.awt.Font("Tahoma", 1, 22)); // NOI18N
        back_btn.setText("Back");
        back_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                back_btnActionPerformed(evt);
            }
        });
        jPanel1.add(back_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(1410, 110, -1, -1));

        delete_btn.setFont(new java.awt.Font("Tahoma", 1, 22)); // NOI18N
        delete_btn.setText("Delete");
        delete_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delete_btnActionPerformed(evt);
            }
        });
        jPanel1.add(delete_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(1250, 110, -1, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fullpagebackgound.jpg"))); // NOI18N
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 1080));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void back_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_back_btnActionPerformed
        dispose();
    }//GEN-LAST:event_back_btnActionPerformed

    private void txtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtKeyReleased
        TableRowSorter<DefaultTableModel> trs = new TableRowSorter<>(table_model);
        users_table.setRowSorter(trs);
        trs.setRowFilter(RowFilter.regexFilter(txt.getText()));
    }//GEN-LAST:event_txtKeyReleased

    private void users_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_users_tableMouseClicked

        
        String status;
        int index = users_table.getSelectedRow();
        if(table_model.getValueAt(index, 6).equals("true")){
            status = "false";
        }
        else{
            status = "true";
        }
        int yn = JOptionPane.showConfirmDialog(null, "Do you want to Change Status of "+ table_model.getValueAt(index, 2) +"", "Select", JOptionPane.YES_NO_OPTION);
        if(yn == 0){
            try{
                String query = "update user set status = '"+ status +"' where email = '"+ table_model.getValueAt(index, 2) +"'";
                stmt = con.createStatement();
                rows = stmt.executeUpdate(query);
                if(rows != 0){
                    JOptionPane.showMessageDialog(null, "Status Changed Successfully!");
                    clearTable();
                    setRecordsToTable();
                }
            }
            catch(SQLException s){
                JOptionPane.showMessageDialog(null, s);
            }
        }
    }//GEN-LAST:event_users_tableMouseClicked

    private boolean userExist(){
        if(txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Enter Email!");
        }
        else{
            try{
                String q = "select * from user where email = '"+ txt.getText() +"'";
                stmt = con.createStatement();
                rs = stmt.executeQuery(q);
                if(rs.next()){
                    return true;
                }
                else{
                    return false;
                }
            }
            catch(SQLException s){
                JOptionPane.showMessageDialog(null, s);
            }
        }
        return false;
    }
    
    private void delete_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delete_btnActionPerformed
        if(txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Enter Email!");
        }
        else{
            if(userExist()){
                int no = JOptionPane.showConfirmDialog(null, "Do you really want to Delete User?","Select", JOptionPane.YES_NO_OPTION);
                if(no == 0){
                    try{
                        String query = "delete from user where email = '"+ txt.getText() +"'";
                        int rows = stmt.executeUpdate(query);
                        if(rows != 0){
                            JOptionPane.showMessageDialog(null, "User is Successfully Deleted!");
                            dispose();
                            new VerifyUsers().setVisible(true);
                        }
                    }
                    catch(SQLException s){
                        JOptionPane.showMessageDialog(null, s);
                    }
                }
            }
            else{
                JOptionPane.showMessageDialog(null, "User Not Exist!");
            }
        }
    }//GEN-LAST:event_delete_btnActionPerformed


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
            java.util.logging.Logger.getLogger(VerifyUsers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VerifyUsers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VerifyUsers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VerifyUsers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VerifyUsers().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton back_btn;
    private javax.swing.JButton delete_btn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField txt;
    private javax.swing.JTable users_table;
    // End of variables declaration//GEN-END:variables
}
