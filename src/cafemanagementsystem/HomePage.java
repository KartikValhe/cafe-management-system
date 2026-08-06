package cafemanagementsystem;

import javax.swing.JOptionPane;

public class HomePage extends javax.swing.JFrame {
    
    public HomePage() {
        initComponents();
        setLocationRelativeTo(null);
        setExtendedState(MAXIMIZED_BOTH);
        managecategory_btn.setVisible(false);
        newproduct_btn.setVisible(false);
        vieweditdeleteproduct_btn.setVisible(false);
        verifyusers_btn.setVisible(false);
    }
    
    public HomePage(int i) {
        initComponents();
        setLocationRelativeTo(null);
        setExtendedState(MAXIMIZED_BOTH);
        managecategory_btn.setVisible(true);
        newproduct_btn.setVisible(true);
        vieweditdeleteproduct_btn.setVisible(true);
        verifyusers_btn.setVisible(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        logout_btn = new javax.swing.JButton();
        placeorder_btn = new javax.swing.JButton();
        viewbills_btn = new javax.swing.JButton();
        changepassword_btn = new javax.swing.JButton();
        exit_btn = new javax.swing.JButton();
        managecategory_btn = new javax.swing.JButton();
        newproduct_btn = new javax.swing.JButton();
        vieweditdeleteproduct_btn = new javax.swing.JButton();
        verifyusers_btn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1920, 1080));
        setMinimumSize(new java.awt.Dimension(1920, 1080));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        logout_btn.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        logout_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logout.png"))); // NOI18N
        logout_btn.setText("Logout");
        logout_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logout_btnActionPerformed(evt);
            }
        });
        getContentPane().add(logout_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(1330, 40, -1, -1));

        placeorder_btn.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        placeorder_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/place order.png"))); // NOI18N
        placeorder_btn.setText("Place Order");
        placeorder_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                placeorder_btnActionPerformed(evt);
            }
        });
        getContentPane().add(placeorder_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 40, -1, -1));

        viewbills_btn.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        viewbills_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/View Bills & Order Placed Details.png"))); // NOI18N
        viewbills_btn.setText("View Bills & Order Placed Details");
        viewbills_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewbills_btnActionPerformed(evt);
            }
        });
        getContentPane().add(viewbills_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 40, -1, -1));

        changepassword_btn.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        changepassword_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/change Password.png"))); // NOI18N
        changepassword_btn.setText("Change Password");
        changepassword_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                changepassword_btnActionPerformed(evt);
            }
        });
        getContentPane().add(changepassword_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 40, -1, -1));

        exit_btn.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        exit_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/exit.png"))); // NOI18N
        exit_btn.setText("Exit");
        exit_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exit_btnActionPerformed(evt);
            }
        });
        getContentPane().add(exit_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(1550, 40, -1, -1));

        managecategory_btn.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        managecategory_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/category.png"))); // NOI18N
        managecategory_btn.setText("Manage Category");
        managecategory_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                managecategory_btnActionPerformed(evt);
            }
        });
        getContentPane().add(managecategory_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 980, -1, -1));

        newproduct_btn.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        newproduct_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/new product.png"))); // NOI18N
        newproduct_btn.setText("New Product");
        newproduct_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                newproduct_btnActionPerformed(evt);
            }
        });
        getContentPane().add(newproduct_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 980, -1, -1));

        vieweditdeleteproduct_btn.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        vieweditdeleteproduct_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/view edit delete product.png"))); // NOI18N
        vieweditdeleteproduct_btn.setText("View, Edit & Delete Product");
        vieweditdeleteproduct_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vieweditdeleteproduct_btnActionPerformed(evt);
            }
        });
        getContentPane().add(vieweditdeleteproduct_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 980, -1, -1));

        verifyusers_btn.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        verifyusers_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/verify users.png"))); // NOI18N
        verifyusers_btn.setText("Verify Users");
        verifyusers_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                verifyusers_btnActionPerformed(evt);
            }
        });
        getContentPane().add(verifyusers_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(1460, 980, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/homepagebackground1.jpg"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void exit_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exit_btnActionPerformed
        int no = JOptionPane.showConfirmDialog(null, "Do You really want to Exit Application?", "Select", JOptionPane.YES_NO_OPTION);
        if(no == 0){
            System.exit(0);
        }
    }//GEN-LAST:event_exit_btnActionPerformed

    private void logout_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logout_btnActionPerformed
        int no = JOptionPane.showConfirmDialog(null, "Do You really want to Logout?", "Select", JOptionPane.YES_NO_OPTION);
        if(no == 0){
            new LoginPage().setVisible(true);
            dispose();
        }
    }//GEN-LAST:event_logout_btnActionPerformed

    private void managecategory_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_managecategory_btnActionPerformed
        new ManageCategory().setVisible(true);
    }//GEN-LAST:event_managecategory_btnActionPerformed

    private void newproduct_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_newproduct_btnActionPerformed
        new AddNewProduct().setVisible(true);
    }//GEN-LAST:event_newproduct_btnActionPerformed

    private void vieweditdeleteproduct_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vieweditdeleteproduct_btnActionPerformed
        new ViewEditDeleteProduct().setVisible(true);
    }//GEN-LAST:event_vieweditdeleteproduct_btnActionPerformed

    private void verifyusers_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_verifyusers_btnActionPerformed
        new VerifyUsers().setVisible(true);
    }//GEN-LAST:event_verifyusers_btnActionPerformed

    private void placeorder_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_placeorder_btnActionPerformed
        new PlaceOrder().setVisible(true);
    }//GEN-LAST:event_placeorder_btnActionPerformed

    private void changepassword_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_changepassword_btnActionPerformed
        new ForgotPassword().setVisible(true);
    }//GEN-LAST:event_changepassword_btnActionPerformed

    private void viewbills_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewbills_btnActionPerformed
        new ViewBillsAndOrderDetails().setVisible(true);
    }//GEN-LAST:event_viewbills_btnActionPerformed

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
            java.util.logging.Logger.getLogger(HomePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(HomePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(HomePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(HomePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HomePage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton changepassword_btn;
    private javax.swing.JButton exit_btn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton logout_btn;
    private javax.swing.JButton managecategory_btn;
    private javax.swing.JButton newproduct_btn;
    private javax.swing.JButton placeorder_btn;
    private javax.swing.JButton verifyusers_btn;
    private javax.swing.JButton viewbills_btn;
    private javax.swing.JButton vieweditdeleteproduct_btn;
    // End of variables declaration//GEN-END:variables
}
