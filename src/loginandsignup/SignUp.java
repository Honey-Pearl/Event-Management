
package loginandsignup;

import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import java.sql.ResultSet;

public class SignUp extends javax.swing.JFrame {


    public SignUp() {
        setUndecorated(true); //no buttons
        
        
        initComponents();

    }
    



    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jToolBar1 = new javax.swing.JToolBar();
        jLabel5 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        Right = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        Login_Text = new javax.swing.JLabel();
        Minimize = new javax.swing.JLabel();
        Exit = new javax.swing.JLabel();
        mname = new javax.swing.JTextField();
        fname = new javax.swing.JTextField();
        lname = new javax.swing.JTextField();
        email = new javax.swing.JTextField();
        contact = new javax.swing.JTextField();
        Signup = new javax.swing.JButton();
        Sign_up_ques = new javax.swing.JLabel();
        Login = new javax.swing.JLabel();
        Email_Text = new javax.swing.JLabel();
        Email_Text1 = new javax.swing.JLabel();
        Email_Text2 = new javax.swing.JLabel();
        Email_Text3 = new javax.swing.JLabel();
        Email_Text4 = new javax.swing.JLabel();
        Email_Text5 = new javax.swing.JLabel();
        Email_Text6 = new javax.swing.JLabel();
        retype = new javax.swing.JPasswordField();
        pass = new javax.swing.JPasswordField();

        jToolBar1.setRollover(true);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setText("X");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setMinimumSize(new java.awt.Dimension(800, 500));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(null);

        Right.setBackground(new java.awt.Color(133, 170, 140));

        jLabel2.setIcon(new javax.swing.ImageIcon("C:\\Users\\psych\\OneDrive\\Documents\\NetBeansProjects\\logo.png")); // NOI18N

        javax.swing.GroupLayout RightLayout = new javax.swing.GroupLayout(Right);
        Right.setLayout(RightLayout);
        RightLayout.setHorizontalGroup(
            RightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, RightLayout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 295, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );
        RightLayout.setVerticalGroup(
            RightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(RightLayout.createSequentialGroup()
                .addGap(96, 96, 96)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 432, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(122, Short.MAX_VALUE))
        );

        jPanel3.add(Right);
        Right.setBounds(470, 0, 330, 650);

        Login_Text.setBackground(new java.awt.Color(109, 149, 118));
        Login_Text.setFont(new java.awt.Font("Sitka Text", 1, 48)); // NOI18N
        Login_Text.setForeground(new java.awt.Color(109, 149, 118));
        Login_Text.setText("SIGNUP");
        jPanel3.add(Login_Text);
        Login_Text.setBounds(130, 30, 250, 61);

        Minimize.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        Minimize.setText("-");
        Minimize.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Minimize.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                MinimizeMouseClicked(evt);
            }
        });
        jPanel3.add(Minimize);
        Minimize.setBounds(420, 0, 10, 40);

        Exit.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        Exit.setText("X");
        Exit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Exit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ExitMouseClicked(evt);
            }
        });
        jPanel3.add(Exit);
        Exit.setBounds(440, 10, 11, 25);

        mname.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        mname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnameActionPerformed(evt);
            }
        });
        jPanel3.add(mname);
        mname.setBounds(250, 120, 140, 34);

        fname.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        fname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fnameActionPerformed(evt);
            }
        });
        jPanel3.add(fname);
        fname.setBounds(60, 120, 140, 34);

        lname.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        lname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lnameActionPerformed(evt);
            }
        });
        jPanel3.add(lname);
        lname.setBounds(60, 190, 330, 34);

        email.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emailActionPerformed(evt);
            }
        });
        jPanel3.add(email);
        email.setBounds(60, 260, 330, 34);

        contact.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        contact.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contactActionPerformed(evt);
            }
        });
        jPanel3.add(contact);
        contact.setBounds(60, 330, 330, 34);

        Signup.setBackground(new java.awt.Color(109, 149, 118));
        Signup.setFont(new java.awt.Font("Monospaced", 1, 14)); // NOI18N
        Signup.setForeground(new java.awt.Color(255, 255, 255));
        Signup.setText("SIGN UP");
        Signup.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Signup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SignupActionPerformed(evt);
            }
        });
        jPanel3.add(Signup);
        Signup.setBounds(60, 530, 330, 27);

        Sign_up_ques.setFont(new java.awt.Font("Sitka Text", 0, 13)); // NOI18N
        Sign_up_ques.setText("Already have an account?");
        jPanel3.add(Sign_up_ques);
        Sign_up_ques.setBounds(60, 580, 170, 17);

        Login.setFont(new java.awt.Font("Sitka Text", 2, 13)); // NOI18N
        Login.setText("Login Now");
        Login.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Login.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LoginMouseClicked(evt);
            }
        });
        jPanel3.add(Login);
        Login.setBounds(230, 580, 66, 17);

        Email_Text.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        Email_Text.setText("Middle Name");
        jPanel3.add(Email_Text);
        Email_Text.setBounds(250, 100, 110, 18);

        Email_Text1.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        Email_Text1.setText("Re-type password");
        jPanel3.add(Email_Text1);
        Email_Text1.setBounds(60, 450, 150, 18);

        Email_Text2.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        Email_Text2.setText("Last Name");
        jPanel3.add(Email_Text2);
        Email_Text2.setBounds(60, 170, 110, 18);

        Email_Text3.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        Email_Text3.setText("First Name");
        jPanel3.add(Email_Text3);
        Email_Text3.setBounds(60, 100, 110, 18);

        Email_Text4.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        Email_Text4.setText("Email");
        jPanel3.add(Email_Text4);
        Email_Text4.setBounds(60, 240, 39, 18);

        Email_Text5.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        Email_Text5.setText("Contact Number");
        jPanel3.add(Email_Text5);
        Email_Text5.setBounds(60, 310, 150, 18);

        Email_Text6.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        Email_Text6.setText("Password");
        jPanel3.add(Email_Text6);
        Email_Text6.setBounds(60, 380, 150, 18);
        jPanel3.add(retype);
        retype.setBounds(60, 470, 330, 34);
        jPanel3.add(pass);
        pass.setBounds(60, 400, 330, 34);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 800, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, 650, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void MinimizeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MinimizeMouseClicked
        this.setState(SignUp.ICONIFIED);
    }//GEN-LAST:event_MinimizeMouseClicked

    private void ExitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ExitMouseClicked
        System.exit(0);
    }//GEN-LAST:event_ExitMouseClicked

    private void mnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnameActionPerformed

    }//GEN-LAST:event_mnameActionPerformed

    private void fnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fnameActionPerformed

    private void lnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lnameActionPerformed

    private void emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailActionPerformed

    private void contactActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contactActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_contactActionPerformed

    private void SignupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SignupActionPerformed
    String password = new String(pass.getPassword()).trim();
    String retypePassword = new String(retype.getPassword()).trim();
    
    if (password.isEmpty() || retypePassword.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill in your password");
        return;
    }
    
    if (!password.equals(retypePassword)) {
        JOptionPane.showMessageDialog(this, "Passwords do not match!");
        return;
    }
    
    String f_name = fname.getText().trim();
    String m_name = mname.getText().trim();
    String l_name = lname.getText().trim();
    String Email = email.getText().trim();
    String passwords = new String(pass.getPassword()).trim();
    String number = contact.getText().trim();
    
    if (!number.matches("^(09)\\d{9}$")) {
        if(number.length() != 11){
            JOptionPane.showMessageDialog(this, "Contact number must be exactly 11 digits.");
        }else if (!number.matches("^(09)*")){
            JOptionPane.showMessageDialog(this, "Please enter valid number.");
        } 
        return;
    }

    String check_user = "SELECT COUNT(*) FROM user_table WHERE Email = ?";
    String insert_user = "INSERT INTO user_table (First_Name, Middle_Name, Last_Name, Email, Password, ContactNum, Role, Status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    
    try (Connection con = MYSQLConnector.connect();
         PreparedStatement check = con.prepareStatement(check_user)) { 
        
        check.setString(1, Email);
        ResultSet result = check.executeQuery();
        
        if (result.next()) {
            int count = result.getInt(1); 
            
            if (count > 0) {
                JOptionPane.showMessageDialog(this, "This email is already taken.");
            } else {
                try (PreparedStatement insert = con.prepareStatement(insert_user)) {
                    insert.setString(1, f_name);
                    insert.setString(2, m_name);
                    insert.setString(3, l_name);
                    insert.setString(4, Email);
                    insert.setString(5, passwords);
                    insert.setString(6, number);
                    insert.setString(7, "Client");
                    insert.setString(8, "Active");
                    
                    int rows = insert.executeUpdate();
                    if (rows > 0) {
                        JOptionPane.showMessageDialog(this, "User has been added successfully.");
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to add the user.");
                    }
                }
            }
        }
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Code Error: " + e.getMessage());
    }

    }//GEN-LAST:event_SignupActionPerformed

    private void LoginMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LoginMouseClicked
        Login LoginFrame = new Login();
        LoginFrame.setVisible(true);
        LoginFrame.setLocationRelativeTo(null);
        LoginFrame.pack();
        LoginFrame.setDefaultCloseOperation(SignUp.EXIT_ON_CLOSE);
        this.dispose();
    }//GEN-LAST:event_LoginMouseClicked



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Email_Text;
    private javax.swing.JLabel Email_Text1;
    private javax.swing.JLabel Email_Text2;
    private javax.swing.JLabel Email_Text3;
    private javax.swing.JLabel Email_Text4;
    private javax.swing.JLabel Email_Text5;
    private javax.swing.JLabel Email_Text6;
    private javax.swing.JLabel Exit;
    private javax.swing.JLabel Login;
    private javax.swing.JLabel Login_Text;
    private javax.swing.JLabel Minimize;
    private javax.swing.JPanel Right;
    private javax.swing.JLabel Sign_up_ques;
    private javax.swing.JButton Signup;
    private javax.swing.JTextField contact;
    private javax.swing.JTextField email;
    private javax.swing.JTextField fname;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JToolBar jToolBar1;
    private javax.swing.JTextField lname;
    private javax.swing.JTextField mname;
    private javax.swing.JPasswordField pass;
    private javax.swing.JPasswordField retype;
    // End of variables declaration//GEN-END:variables
}
