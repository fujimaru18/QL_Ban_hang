package View;

import java.awt.Color;
import javax.swing.JOptionPane;
import Controller.LoginController;
import View.Menu;
import Model.User;
import util.Constants.UIConstants;

public class LoginView extends javax.swing.JFrame {

    LoginController loginCtr = new LoginController();

    public LoginView() {
        initComponents();
        setLocationRelativeTo(null);
        
    }

    public void clearTextField() {
        txtUserName.setText("");
        txtPassword.setText("");
        txtUserName.requestFocus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        pnAll = new javax.swing.JPanel();
        lblTittle = new javax.swing.JLabel();
        pnContent = new javax.swing.JPanel();
        txtPassword = new javax.swing.JPasswordField();
        txtUserName = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        lblUser = new javax.swing.JLabel();
        pnButton = new javax.swing.JPanel();
        btnLogin = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Đăng nhập");
        setBackground(UIConstants.PANEL_BG);
        setCursor(UIConstants.SHARED_CURSOR);
        setLocationByPlatform(true);

        pnAll.setBackground(UIConstants.PANEL_BG);
        pnAll.setBorder(UIConstants.PANEL_PADDING);
        pnAll.setPreferredSize(new java.awt.Dimension(420, 250));
        pnAll.setLayout(new java.awt.BorderLayout());

        lblTittle.setBackground(UIConstants.TITLE_COLOR_BG);
        lblTittle.setFont(UIConstants.TITLE_FONT);
        lblTittle.setForeground(UIConstants.TEXT_COLOR);
        lblTittle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTittle.setText("Đăng nhập");
        lblTittle.setMaximumSize(new java.awt.Dimension(600, 40));
        lblTittle.setMinimumSize(new java.awt.Dimension(0, 0));
        lblTittle.setOpaque(true);
        lblTittle.setPreferredSize(new java.awt.Dimension(600, 40));
        pnAll.add(lblTittle, java.awt.BorderLayout.NORTH);

        pnContent.setBackground(UIConstants.PANEL_BG);
        pnContent.setFont(UIConstants.DEFAULT_FONT);
        pnContent.setLayout(new java.awt.GridBagLayout());

        txtPassword.setFont(UIConstants.DEFAULT_FONT);
        txtPassword.setToolTipText("");
        txtPassword.setMaximumSize(new java.awt.Dimension(70, 30));
        txtPassword.setMinimumSize(new java.awt.Dimension(0, 0));
        txtPassword.setPreferredSize(new java.awt.Dimension(70, 30));
        txtPassword.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtPasswordFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtPasswordFocusLost(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.ipadx = 100;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnContent.add(txtPassword, gridBagConstraints);

        txtUserName.setFont(UIConstants.DEFAULT_FONT);
        txtUserName.setForeground(UIConstants.TEXT_COLOR);
        txtUserName.setToolTipText("Mật khẩu");
        txtUserName.setMaximumSize(new java.awt.Dimension(70, 30));
        txtUserName.setMinimumSize(new java.awt.Dimension(0, 0));
        txtUserName.setPreferredSize(new java.awt.Dimension(70, 30));
        txtUserName.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtUserNameFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtUserNameFocusLost(evt);
            }
        });
        txtUserName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUserNameActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.ipadx = 100;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnContent.add(txtUserName, gridBagConstraints);

        lblPassword.setFont(UIConstants.DEFAULT_FONT);
        lblPassword.setForeground(UIConstants.TEXT_COLOR);
        lblPassword.setText("Password:");
        lblPassword.setMaximumSize(new java.awt.Dimension(70, 30));
        lblPassword.setMinimumSize(new java.awt.Dimension(0, 0));
        lblPassword.setPreferredSize(new java.awt.Dimension(70, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnContent.add(lblPassword, gridBagConstraints);

        lblUser.setFont(UIConstants.DEFAULT_FONT);
        lblUser.setForeground(UIConstants.TEXT_COLOR);
        lblUser.setText("User:");
        lblUser.setMaximumSize(new java.awt.Dimension(70, 30));
        lblUser.setMinimumSize(new java.awt.Dimension(0, 0));
        lblUser.setPreferredSize(new java.awt.Dimension(70, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnContent.add(lblUser, gridBagConstraints);

        pnAll.add(pnContent, java.awt.BorderLayout.CENTER);

        pnButton.setBackground(UIConstants.PANEL_BG);

        btnLogin.setBackground(UIConstants.BUTTON_COLOR_BG);
        btnLogin.setFont(UIConstants.DEFAULT_FONT);
        btnLogin.setForeground(UIConstants.TEXT_COLOR);
        btnLogin.setText("Login");
        btnLogin.setFocusPainted(false);
        btnLogin.setMaximumSize(new java.awt.Dimension(100, 35));
        btnLogin.setMinimumSize(new java.awt.Dimension(0, 0));
        btnLogin.setPreferredSize(UIConstants.BUTTON_SIZE);
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });
        pnButton.add(btnLogin);

        pnAll.add(pnButton, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnAll, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtUserNameFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtUserNameFocusGained
        if (txtUserName.getText().equals("Tên tài khoản")) {
            txtUserName.setText("");
            txtUserName.setForeground(Color.BLACK);
        }
    }//GEN-LAST:event_txtUserNameFocusGained

    private void txtUserNameFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtUserNameFocusLost
        if (txtUserName.getText().isEmpty()) {
            txtUserName.setForeground(Color.GRAY);
            txtUserName.setText("Tên tài khoản");
        }
    }//GEN-LAST:event_txtUserNameFocusLost

    private void txtPasswordFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtPasswordFocusGained
        if (String.valueOf(txtPassword.getPassword()).equals("Mật khẩu")) {
            txtPassword.setText("");
            txtPassword.setEchoChar('•');
            txtPassword.setForeground(Color.BLACK);
        }
    }//GEN-LAST:event_txtPasswordFocusGained

    private void txtPasswordFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtPasswordFocusLost
        if (String.valueOf(txtPassword.getPassword()).isEmpty()) {
            txtPassword.setForeground(Color.GRAY);
            txtPassword.setText("Mật khẩu");
            txtPassword.setEchoChar((char) 0); // Tạm tắt mask
        }
    }//GEN-LAST:event_txtPasswordFocusLost

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        String username = txtUserName.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        User user = loginCtr.login(username, password);
        if (user != null) {
           // new Menu(user).setVisible(true);
           new Home(user).setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(null, "Sai tài khoản hoặc mật khẩu", "Lỗi", JOptionPane.ERROR_MESSAGE);
            this.dispose();

        }

    }//GEN-LAST:event_btnLoginActionPerformed

    private void txtUserNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUserNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUserNameActionPerformed

//    public static void main(String args[]) {
//        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
//        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
//         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
//         */
//        try {
//            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
//                if ("Nimbus".equals(info.getName())) {
//                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
//                    break;
//                }
//            }
//        } catch (ClassNotFoundException ex) {
//            java.util.logging.Logger.getLogger(LoginView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (InstantiationException ex) {
//            java.util.logging.Logger.getLogger(LoginView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (IllegalAccessException ex) {
//            java.util.logging.Logger.getLogger(LoginView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
//            java.util.logging.Logger.getLogger(LoginView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        }
//        //</editor-fold>
//        java.awt.EventQueue.invokeLater(new Runnable() {
//            public void run() {
//                new LoginView().setVisible(true);
//            }
//        });
//    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblTittle;
    private javax.swing.JLabel lblUser;
    private javax.swing.JPanel pnAll;
    private javax.swing.JPanel pnButton;
    private javax.swing.JPanel pnContent;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUserName;
    // End of variables declaration//GEN-END:variables
}
