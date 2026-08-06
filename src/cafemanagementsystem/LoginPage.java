package cafemanagementsystem;


import java.awt.Color;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import service.DatabaseConnection;


public class LoginPage extends javax.swing.JFrame {

    private static Connection con = DatabaseConnection.getConnection();
    private static Statement stmt = null;
    private static ResultSet rs = null;
    public static String email = null;
    
    public LoginPage() {
        initComponents();
        
        //this.setBackground(new Color(0, 0, 0, 0));
        //setLocationRelativeTo(null);
        jPanel1.setBackground(new Color(0, 0, 0, 0));
        jPanel1.setOpaque(false);
    }

    public boolean emailExist() throws SQLException{
        try {
            String squery = "SELECT email FROM user WHERE email = '" + emailid_txt.getText() + "'";
            stmt = con.createStatement();

            rs = stmt.executeQuery(squery);
            if(rs.next()){
                return true;
            }
            else{
                JOptionPane.showMessageDialog(null, "In this Email Id User is Not Exist Please Sign Up");
                return false;
            }
           
        } catch (SQLException s) {
            JOptionPane.showMessageDialog(null, s);
        }
        return false;
    }
    
    public boolean userExist() throws SQLException {
        if(emailExist()){
            try {
                String squery = "SELECT email FROM user WHERE email = '" + emailid_txt.getText() + "' and password = '" + password_txt.getText() + "'";
                stmt = con.createStatement();

                rs = stmt.executeQuery(squery);
                if(rs.next()){
                    return true;
                }
                else{
                    JOptionPane.showMessageDialog(null, "Please Enter Correct Pssword!");
                    return false;
                }


            } catch (SQLException s) {
                JOptionPane.showMessageDialog(null, s);
            }
            return false;
        }
        return false;
    }

    public boolean userAccess()throws SQLException{
        if(userExist()){
            try {
                String squery = "SELECT email FROM user WHERE email = '" + emailid_txt.getText() + "' and status = 'true'";
                stmt = con.createStatement();

                rs = stmt.executeQuery(squery);
                if(rs.next()){
                    return true;
                }
                else{
                    JOptionPane.showMessageDialog(null, "Wait for Admin Approval!");
                    return false;
                }
            } catch (SQLException s) {
                JOptionPane.showMessageDialog(null, s);
            }
        }
        return false;
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        emailid_txt = new javax.swing.JTextField();
        password_txt = new javax.swing.JPasswordField();
        userlogin_btn = new javax.swing.JButton();
        exit_btn = new javax.swing.JButton();
        forgotpassword_btn = new javax.swing.JButton();
        signup_btn = new javax.swing.JButton();
        adminlogin_btn = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1920, 1080));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 48)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Login Here!");

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel2.setText("Enter Email:");

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel3.setText("Enter Password:");

        emailid_txt.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N

        password_txt.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N

        userlogin_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        userlogin_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/login.png"))); // NOI18N
        userlogin_btn.setText("User Login");
        userlogin_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                userlogin_btnActionPerformed(evt);
            }
        });

        exit_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        exit_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/exit.png"))); // NOI18N
        exit_btn.setText("Exit");
        exit_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exit_btnActionPerformed(evt);
            }
        });

        forgotpassword_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        forgotpassword_btn.setText("Forgot Password?");
        forgotpassword_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                forgotpassword_btnActionPerformed(evt);
            }
        });

        signup_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        signup_btn.setText("Signup");
        signup_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signup_btnActionPerformed(evt);
            }
        });

        adminlogin_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        adminlogin_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/login.png"))); // NOI18N
        adminlogin_btn.setText("Admin Login");
        adminlogin_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                adminlogin_btnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(password_txt, javax.swing.GroupLayout.DEFAULT_SIZE, 389, Short.MAX_VALUE)
                            .addComponent(emailid_txt))
                        .addGap(330, 330, 330))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 317, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(515, 515, 515))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(forgotpassword_btn)
                    .addComponent(userlogin_btn))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(signup_btn)
                        .addGap(34, 34, 34)
                        .addComponent(exit_btn))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(adminlogin_btn)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(63, 63, 63)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(emailid_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(password_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(50, 50, 50)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(userlogin_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(adminlogin_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(forgotpassword_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(signup_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(exit_btn))
                .addContainerGap(72, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 270, 620, 490));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/firstpagebackground.jpg"))); // NOI18N
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void exit_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exit_btnActionPerformed
        int no = JOptionPane.showConfirmDialog(null, "Do You really want to Exit Application?", "Select", JOptionPane.YES_NO_OPTION);
        if(no == 0){
            System.exit(0);
        }
    }//GEN-LAST:event_exit_btnActionPerformed

    private void userlogin_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_userlogin_btnActionPerformed
        if(emailid_txt.getText().equals("")){
           JOptionPane.showMessageDialog(null, "Please Enter Email!");
        }
        else if(password_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Please Enter Password!");
        }
        else{
            email = emailid_txt.getText();
            try {
                if (userAccess()) {
                    new HomePage().setVisible(true);
                    dispose();
                }
            } catch (SQLException s) {
                JOptionPane.showMessageDialog(null, s);
                
            }
        }
    }//GEN-LAST:event_userlogin_btnActionPerformed

    private void adminlogin_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_adminlogin_btnActionPerformed
        if(emailid_txt.getText().equals("")){
           JOptionPane.showMessageDialog(null, "Please Enter Email!");
        }
        else if(password_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Please Enter Password!");
        }
        else{
            try{
            String squery = "SELECT * FROM admin WHERE email = '"+ emailid_txt.getText() +"' and password = '"+ password_txt.getText() +"'";
            stmt = con.createStatement();
            rs = stmt.executeQuery(squery);
            
            if(rs.next()){ 
                new HomePage(1).setVisible(true);
                dispose();
            }
            else{
                
            }
        }
        catch(SQLException s){
            JOptionPane.showMessageDialog(null, s);
        }
        }
    }//GEN-LAST:event_adminlogin_btnActionPerformed

    private void signup_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signup_btnActionPerformed
        new SignUpPage().setVisible(true);
        dispose();
    }//GEN-LAST:event_signup_btnActionPerformed

    private void forgotpassword_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_forgotpassword_btnActionPerformed
        new ForgotPassword().setVisible(true);
        dispose();
    }//GEN-LAST:event_forgotpassword_btnActionPerformed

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
            java.util.logging.Logger.getLogger(LoginPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(LoginPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(LoginPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LoginPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginPage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton adminlogin_btn;
    private javax.swing.JTextField emailid_txt;
    private javax.swing.JButton exit_btn;
    private javax.swing.JButton forgotpassword_btn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField password_txt;
    private javax.swing.JButton signup_btn;
    private javax.swing.JButton userlogin_btn;
    // End of variables declaration//GEN-END:variables
}
