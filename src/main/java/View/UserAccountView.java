package view;

import Model.User;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import Controller.UserAccountController;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import util.Constants.UIConstants;

public class UserAccountView extends javax.swing.JPanel {

    private List<User> userList;
    private DefaultTableModel model;
    private UserAccountController userAccountCtrl;

    public UserAccountView() {
        initComponents();
        userList = new ArrayList<>();
        model = new DefaultTableModel();
        userAccountCtrl = new UserAccountController();
        loadTable();
        tblUserAccount.getTableHeader().setFont(UIConstants.DEFAULT_FONT);
        tblUserAccount.getTableHeader().setBackground(UIConstants.TABLE_HEADER_BG);
    }

    public void loadTable() {
        userList = userAccountCtrl.getAll();
        model = (DefaultTableModel) tblUserAccount.getModel();
        model.setRowCount(0);
        try {
            for (User u : userList) {
                model.addRow(new Object[]{
                    u.getFullName(),
                    u.getUserName(),
                    u.getPassword(),
                    u.getRole(),
                    u.getStatus()
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clear() {
        txtName.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        txtRole.setSelectedItem("Admin");
        txtStatus.setSelectedItem("Đang hoạt động");
        txtName.requestFocus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        lblTittle = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblUserAccount = new javax.swing.JTable();
        pnBottom = new javax.swing.JPanel();
        pnText = new javax.swing.JPanel();
        lblName = new javax.swing.JLabel();
        lblUserName = new javax.swing.JLabel();
        lblPassword = new javax.swing.JLabel();
        lblRole = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        txtUsername = new javax.swing.JTextField();
        txtPassword = new javax.swing.JTextField();
        txtStatus = new javax.swing.JComboBox<>();
        txtRole = new javax.swing.JComboBox<>();
        pnButton = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnSearch = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnReload = new javax.swing.JButton();

        setBackground(UIConstants.PANEL_BG);
        setBorder(UIConstants.PANEL_PADDING);
        setMaximumSize(new java.awt.Dimension(942, 770));
        setMinimumSize(new java.awt.Dimension(0, 0));
        setPreferredSize(new java.awt.Dimension(942, 770));
        setLayout(new java.awt.BorderLayout());

        lblTittle.setBackground(UIConstants.TITLE_COLOR_BG);
        lblTittle.setFont(UIConstants.TITLE_FONT);
        lblTittle.setForeground(UIConstants.TEXT_COLOR);
        lblTittle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTittle.setText("TÀI KHOẢN");
        lblTittle.setMaximumSize(new java.awt.Dimension(942, 40));
        lblTittle.setMinimumSize(new java.awt.Dimension(0, 0));
        lblTittle.setOpaque(true);
        lblTittle.setPreferredSize(new java.awt.Dimension(942, 40));
        add(lblTittle, java.awt.BorderLayout.NORTH);

        jScrollPane1.setBackground(UIConstants.PANEL_BG);
        jScrollPane1.setBorder(UIConstants.PANEL_PADDING);
        jScrollPane1.setForeground(UIConstants.TEXT_COLOR);
        jScrollPane1.setMaximumSize(new java.awt.Dimension(942, 550));
        jScrollPane1.setMinimumSize(new java.awt.Dimension(0, 0));
        jScrollPane1.setName(""); // NOI18N
        jScrollPane1.setPreferredSize(new java.awt.Dimension(942, 550));

        tblUserAccount.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblUserAccount.setFont(UIConstants.DEFAULT_FONT);
        tblUserAccount.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Họ tên", "Username", "Password", "Chức vụ", "Trạng thái"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblUserAccount.setMaximumSize(new java.awt.Dimension(942, 550));
        tblUserAccount.setMinimumSize(new java.awt.Dimension(0, 0));
        tblUserAccount.setName(""); // NOI18N
        tblUserAccount.setPreferredSize(new java.awt.Dimension(942, 550));
        tblUserAccount.setRowHeight(UIConstants.TABLE_ROW_HEIGHT);
        tblUserAccount.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblUserAccount.getTableHeader().setReorderingAllowed(false);
        tblUserAccount.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblUserAccountMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblUserAccount);
        if (tblUserAccount.getColumnModel().getColumnCount() > 0) {
            tblUserAccount.getColumnModel().getColumn(4).setPreferredWidth(100);
        }

        add(jScrollPane1, java.awt.BorderLayout.CENTER);

        pnBottom.setBackground(UIConstants.PANEL_BG);
        pnBottom.setMaximumSize(new java.awt.Dimension(942, 280));
        pnBottom.setPreferredSize(new java.awt.Dimension(942, 280));
        pnBottom.setLayout(new java.awt.BorderLayout());

        pnText.setBackground(UIConstants.PANEL_BG);
        pnText.setMaximumSize(new java.awt.Dimension(742, 230));
        pnText.setPreferredSize(new java.awt.Dimension(742, 230));
        pnText.setLayout(new java.awt.GridBagLayout());

        lblName.setFont(UIConstants.DEFAULT_FONT);
        lblName.setForeground(UIConstants.TEXT_COLOR);
        lblName.setText("Họ tên:");
        lblName.setMaximumSize(new java.awt.Dimension(70, 30));
        lblName.setMinimumSize(new java.awt.Dimension(0, 0));
        lblName.setPreferredSize(new java.awt.Dimension(70, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(lblName, gridBagConstraints);

        lblUserName.setFont(UIConstants.DEFAULT_FONT);
        lblUserName.setForeground(UIConstants.TEXT_COLOR);
        lblUserName.setText("Username:");
        lblUserName.setMaximumSize(new java.awt.Dimension(70, 30));
        lblUserName.setMinimumSize(new java.awt.Dimension(0, 0));
        lblUserName.setPreferredSize(new java.awt.Dimension(70, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(lblUserName, gridBagConstraints);

        lblPassword.setFont(UIConstants.DEFAULT_FONT);
        lblPassword.setForeground(UIConstants.TEXT_COLOR);
        lblPassword.setText("Password:");
        lblPassword.setMaximumSize(new java.awt.Dimension(70, 30));
        lblPassword.setMinimumSize(new java.awt.Dimension(0, 0));
        lblPassword.setPreferredSize(new java.awt.Dimension(70, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(lblPassword, gridBagConstraints);

        lblRole.setFont(UIConstants.DEFAULT_FONT);
        lblRole.setForeground(UIConstants.TEXT_COLOR);
        lblRole.setText("Chức vụ:");
        lblRole.setMaximumSize(new java.awt.Dimension(70, 30));
        lblRole.setMinimumSize(new java.awt.Dimension(0, 0));
        lblRole.setPreferredSize(new java.awt.Dimension(70, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(lblRole, gridBagConstraints);

        lblStatus.setFont(UIConstants.DEFAULT_FONT);
        lblStatus.setForeground(UIConstants.TEXT_COLOR);
        lblStatus.setText("Trạng thái:");
        lblStatus.setMaximumSize(new java.awt.Dimension(70, 30));
        lblStatus.setMinimumSize(new java.awt.Dimension(0, 0));
        lblStatus.setPreferredSize(new java.awt.Dimension(70, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(lblStatus, gridBagConstraints);

        txtName.setFont(UIConstants.DEFAULT_FONT);
        txtName.setForeground(UIConstants.TEXT_COLOR);
        txtName.setMaximumSize(new java.awt.Dimension(430, 30));
        txtName.setMinimumSize(new java.awt.Dimension(0, 0));
        txtName.setPreferredSize(UIConstants.TEXTFIELD_SIZE);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.ipadx = 100;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(txtName, gridBagConstraints);

        txtUsername.setFont(UIConstants.DEFAULT_FONT);
        txtUsername.setForeground(UIConstants.TEXT_COLOR);
        txtUsername.setMaximumSize(new java.awt.Dimension(430, 30));
        txtUsername.setMinimumSize(new java.awt.Dimension(0, 0));
        txtUsername.setPreferredSize(UIConstants.TEXTFIELD_SIZE);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.ipadx = 100;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(txtUsername, gridBagConstraints);

        txtPassword.setFont(UIConstants.DEFAULT_FONT);
        txtPassword.setForeground(UIConstants.TEXT_COLOR);
        txtPassword.setMaximumSize(new java.awt.Dimension(430, 30));
        txtPassword.setMinimumSize(new java.awt.Dimension(0, 0));
        txtPassword.setPreferredSize(UIConstants.TEXTFIELD_SIZE);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.ipadx = 100;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(txtPassword, gridBagConstraints);

        txtStatus.setFont(UIConstants.DEFAULT_FONT);
        txtStatus.setForeground(UIConstants.TEXT_COLOR);
        txtStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Đang hoạt động", "Đã nghỉ" }));
        txtStatus.setMaximumSize(new java.awt.Dimension(430, 30));
        txtStatus.setMinimumSize(new java.awt.Dimension(0, 0));
        txtStatus.setPreferredSize(UIConstants.TEXTFIELD_SIZE);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.ipadx = 100;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(txtStatus, gridBagConstraints);

        txtRole.setFont(UIConstants.DEFAULT_FONT);
        txtRole.setForeground(UIConstants.TEXT_COLOR);
        txtRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Admin", "Employee" }));
        txtRole.setMaximumSize(new java.awt.Dimension(430, 30));
        txtRole.setMinimumSize(new java.awt.Dimension(0, 0));
        txtRole.setPreferredSize(UIConstants.TEXTFIELD_SIZE);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.ipadx = 100;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(txtRole, gridBagConstraints);

        pnBottom.add(pnText, java.awt.BorderLayout.CENTER);

        pnButton.setBackground(UIConstants.PANEL_BG);
        pnButton.setMaximumSize(new java.awt.Dimension(300, 230));
        pnButton.setPreferredSize(new java.awt.Dimension(300, 230));
        pnButton.setLayout(new java.awt.GridBagLayout());

        btnAdd.setBackground(UIConstants.BUTTON_COLOR_BG);
        btnAdd.setFont(UIConstants.DEFAULT_FONT);
        btnAdd.setForeground(UIConstants.TEXT_COLOR);
        btnAdd.setText("Thêm ");
        btnAdd.setFocusPainted(false);
        btnAdd.setMaximumSize(new java.awt.Dimension(100, 35));
        btnAdd.setMinimumSize(new java.awt.Dimension(0, 0));
        btnAdd.setPreferredSize(UIConstants.BUTTON_SIZE);
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnButton.add(btnAdd, gridBagConstraints);

        btnUpdate.setBackground(UIConstants.BUTTON_COLOR_BG);
        btnUpdate.setFont(UIConstants.DEFAULT_FONT);
        btnUpdate.setForeground(UIConstants.TEXT_COLOR);
        btnUpdate.setText("Cập nhật");
        btnUpdate.setFocusPainted(false);
        btnUpdate.setMaximumSize(new java.awt.Dimension(100, 35));
        btnUpdate.setMinimumSize(new java.awt.Dimension(0, 0));
        btnUpdate.setPreferredSize(UIConstants.BUTTON_SIZE);
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnButton.add(btnUpdate, gridBagConstraints);

        btnSearch.setBackground(UIConstants.BUTTON_COLOR_BG);
        btnSearch.setFont(UIConstants.DEFAULT_FONT);
        btnSearch.setForeground(UIConstants.TEXT_COLOR);
        btnSearch.setText("Tìm kiếm");
        btnSearch.setFocusPainted(false);
        btnSearch.setMaximumSize(new java.awt.Dimension(100, 35));
        btnSearch.setMinimumSize(new java.awt.Dimension(0, 0));
        btnSearch.setPreferredSize(UIConstants.BUTTON_SIZE);
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnButton.add(btnSearch, gridBagConstraints);

        btnDelete.setBackground(UIConstants.BUTTON_COLOR_BG);
        btnDelete.setFont(UIConstants.DEFAULT_FONT);
        btnDelete.setForeground(UIConstants.TEXT_COLOR);
        btnDelete.setText("Xóa");
        btnDelete.setFocusPainted(false);
        btnDelete.setMaximumSize(new java.awt.Dimension(100, 35));
        btnDelete.setMinimumSize(new java.awt.Dimension(0, 0));
        btnDelete.setPreferredSize(UIConstants.BUTTON_SIZE);
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnButton.add(btnDelete, gridBagConstraints);

        btnReload.setBackground(UIConstants.BUTTON_COLOR_BG);
        btnReload.setFont(UIConstants.DEFAULT_FONT);
        btnReload.setForeground(UIConstants.TEXT_COLOR);
        btnReload.setText("Reload");
        btnReload.setFocusPainted(false);
        btnReload.setMaximumSize(new java.awt.Dimension(100, 35));
        btnReload.setMinimumSize(new java.awt.Dimension(0, 0));
        btnReload.setPreferredSize(UIConstants.BUTTON_SIZE);
        btnReload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReloadActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnButton.add(btnReload, gridBagConstraints);

        pnBottom.add(pnButton, java.awt.BorderLayout.EAST);

        add(pnBottom, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        // TODO add your handling code here:
        String fullName = txtName.getText().trim();
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();
        String role = (String) txtRole.getSelectedItem();
        String status = (String) txtStatus.getSelectedItem();
        try {
            if (fullName.isEmpty() || username.isEmpty() || password.isEmpty() || role.isEmpty() || status.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Vui lòng nhập đủ thông tin");
                txtName.requestFocus();
                return;
            }

            if (!username.matches("^[a-zA-Z0-9]+$")) {
                JOptionPane.showMessageDialog(null, "Username chỉ chứa chữ và số, không có ký tự đặc biệt và dấu cách");
                txtUsername.requestFocus();
                return;
            }

            if (password.length() < 8) {
                JOptionPane.showMessageDialog(null, "Mật khẩu quá yếu, vui lòng nhập hơn 8 kí tự");
                txtPassword.requestFocus();
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        User user = new User(0, fullName, username, password, role, status);
        if (userAccountCtrl.insert(user)) {
            JOptionPane.showMessageDialog(null, "Thêm tài khoản thành công !!!");
            clear();
            loadTable();
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnReloadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReloadActionPerformed
        // TODO add your handling code here:
        clear();
        loadTable();
    }//GEN-LAST:event_btnReloadActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        // TODO add your handling code here:
        int selectedIndex = tblUserAccount.getSelectedRow();

        String fullName = txtName.getText().trim();
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();
        String role = (String) txtRole.getSelectedItem();
        String status = (String) txtStatus.getSelectedItem();

        User u = userList.get(selectedIndex);
        int id = u.getUserId();
        try {
            if (fullName.isEmpty() || username.isEmpty() || password.isEmpty() || role.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Vui lòng nhập đủ thông tin");
                txtName.requestFocus();
                return;
            }

            if (!username.matches("^[a-zA-Z0-9]+$")) {
                JOptionPane.showMessageDialog(null, "Username chỉ chứa chữ và số, không có ký tự đặc biệt và dấu cách");
                txtUsername.requestFocus();
                return;
            }

            if (password.length() < 8) {
                JOptionPane.showMessageDialog(null, "Mật khẩu quá yếu, vui lòng nhập hơn 8 kí tự");
                txtPassword.requestFocus();
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        User user = new User(id, fullName, username, password, role, status);
        int confirm = JOptionPane.showConfirmDialog(null, "Bạn có muốn cập nhật không?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (userAccountCtrl.update(user)) {
                JOptionPane.showMessageDialog(null, "Cập nhật thành công!");
                clear();
                loadTable();
            } else {
                JOptionPane.showMessageDialog(null, "Cập nhật thất bại!");
            }
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        // TODO add your handling code here:
        String keyword = txtName.getText().trim();
        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nhập họ tên để tìm kiếm");
            txtName.requestFocus();
            return;
        }

        List<User> list = userAccountCtrl.searchByName(keyword);
        model = (DefaultTableModel) tblUserAccount.getModel();
        model.setRowCount(0);

        for (User u : list) {
            model.addRow(new Object[]{
                u.getFullName(), u.getUserName(), u.getPassword(), u.getRole(), u.getStatus()
            });
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // TODO add your handling code here:
        int selectedIndex = tblUserAccount.getSelectedRow();
        User u = userList.get(selectedIndex);
        int id = u.getUserId();

        int confirm = JOptionPane.showConfirmDialog(null, "Bạn có muốn xóa tài khoản không?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (userAccountCtrl.delete(id)) {
                clear();
                loadTable();
                JOptionPane.showMessageDialog(null, "Xóa tài khoản thành công", "Thông Báo", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void tblUserAccountMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblUserAccountMouseClicked
        // TODO add your handling code here:
        int row = tblUserAccount.getSelectedRow();

        if (row >= 0 && row < userList.size()) {
            User u = userList.get(row);
            txtName.setText(u.getFullName());
            txtUsername.setText(u.getUserName());
            txtPassword.setText(u.getPassword());
            txtRole.setSelectedItem(u.getRole());
            txtStatus.setSelectedItem(u.getStatus());
        }
    }//GEN-LAST:event_tblUserAccountMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnReload;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblRole;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTittle;
    private javax.swing.JLabel lblUserName;
    private javax.swing.JPanel pnBottom;
    private javax.swing.JPanel pnButton;
    private javax.swing.JPanel pnText;
    private javax.swing.JTable tblUserAccount;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtPassword;
    private javax.swing.JComboBox<String> txtRole;
    private javax.swing.JComboBox<String> txtStatus;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
