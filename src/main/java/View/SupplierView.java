package View;

import java.util.List;
import Model.Supplier;
import java.util.ArrayList;
import Controller.SupplierController;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import util.Constants.UIConstants;

public class SupplierView extends javax.swing.JPanel {

    private List<Supplier> supplierList;
    private SupplierController supController = new SupplierController();
    private DefaultTableModel model;

    public SupplierView() {
        initComponents();
        supplierList = new ArrayList<>();
        model = new DefaultTableModel();
        loadTable();
        tblSupplier.getTableHeader().setFont(UIConstants.DEFAULT_FONT);
        tblSupplier.getTableHeader().setBackground(UIConstants.TABLE_HEADER_BG);
    }

    public void loadTable() {
        supplierList = supController.getAll();
        model = (DefaultTableModel) tblSupplier.getModel();
        model.setRowCount(0);
        try {
            for (Supplier s : supplierList) {
                model.addRow(new Object[]{
                    s.getName(),
                    s.getPhone_number(),
                    s.getAddress(),
                    s.getEmail()
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clear() {
        txtName.setText("");
        txtPhoneNumber.setText("");
        txtAddress.setText("");
        txtEmail.setText("");
        txtName.requestFocus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        lblTittle = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSupplier = new javax.swing.JTable();
        pnBottom = new javax.swing.JPanel();
        pnText = new javax.swing.JPanel();
        lblNCC = new javax.swing.JLabel();
        lblSĐT = new javax.swing.JLabel();
        lblDiaChi = new javax.swing.JLabel();
        lblEmail = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        txtPhoneNumber = new javax.swing.JTextField();
        txtAddress = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        pnButton = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnReload = new javax.swing.JButton();
        btnSearch = new javax.swing.JButton();

        setBackground(UIConstants.PANEL_BG);
        setBorder(UIConstants.PANEL_PADDING);
        setMaximumSize(new java.awt.Dimension(842, 770));
        setMinimumSize(new java.awt.Dimension(0, 0));
        setPreferredSize(new java.awt.Dimension(942, 770));
        setLayout(new java.awt.BorderLayout());

        lblTittle.setBackground(UIConstants.TITLE_COLOR_BG);
        lblTittle.setFont(UIConstants.TITLE_FONT);
        lblTittle.setForeground(UIConstants.TEXT_COLOR);
        lblTittle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTittle.setText("NHÀ CUNG CẤP");
        lblTittle.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblTittle.setMaximumSize(new java.awt.Dimension(942, 40));
        lblTittle.setMinimumSize(new java.awt.Dimension(0, 0));
        lblTittle.setOpaque(true);
        lblTittle.setPreferredSize(new java.awt.Dimension(942, 40));
        add(lblTittle, java.awt.BorderLayout.NORTH);

        jScrollPane1.setBackground(UIConstants.PANEL_BG);
        jScrollPane1.setBorder(UIConstants.PANEL_PADDING);
        jScrollPane1.setMaximumSize(new java.awt.Dimension(942, 600));
        jScrollPane1.setMinimumSize(new java.awt.Dimension(0, 0));
        jScrollPane1.setName(""); // NOI18N
        jScrollPane1.setPreferredSize(new java.awt.Dimension(942, 600));

        tblSupplier.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblSupplier.setFont(UIConstants.DEFAULT_FONT);
        tblSupplier.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Tên NCC", "SĐT", "Địa chỉ", "Email"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblSupplier.setMaximumSize(new java.awt.Dimension(942, 600));
        tblSupplier.setMinimumSize(new java.awt.Dimension(0, 0));
        tblSupplier.setPreferredSize(new java.awt.Dimension(942, 600));
        tblSupplier.setRowHeight(UIConstants.TABLE_ROW_HEIGHT);
        tblSupplier.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblSupplier.getTableHeader().setReorderingAllowed(false);
        tblSupplier.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSupplierMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblSupplier);
        if (tblSupplier.getColumnModel().getColumnCount() > 0) {
            tblSupplier.getColumnModel().getColumn(0).setPreferredWidth(200);
            tblSupplier.getColumnModel().getColumn(1).setPreferredWidth(100);
            tblSupplier.getColumnModel().getColumn(2).setPreferredWidth(150);
            tblSupplier.getColumnModel().getColumn(3).setPreferredWidth(150);
        }

        add(jScrollPane1, java.awt.BorderLayout.CENTER);

        pnBottom.setBackground(UIConstants.PANEL_BG);
        pnBottom.setMaximumSize(new java.awt.Dimension(942, 230));
        pnBottom.setMinimumSize(new java.awt.Dimension(0, 0));
        pnBottom.setPreferredSize(new java.awt.Dimension(942, 230));
        pnBottom.setLayout(new java.awt.BorderLayout());

        pnText.setBackground(UIConstants.PANEL_BG);
        pnText.setMaximumSize(new java.awt.Dimension(742, 230));
        pnText.setMinimumSize(new java.awt.Dimension(0, 0));
        pnText.setPreferredSize(new java.awt.Dimension(742, 230));
        pnText.setLayout(new java.awt.GridBagLayout());

        lblNCC.setFont(UIConstants.DEFAULT_FONT);
        lblNCC.setForeground(UIConstants.TEXT_COLOR);
        lblNCC.setText("Tên NCC:");
        lblNCC.setMaximumSize(new java.awt.Dimension(70, 30));
        lblNCC.setMinimumSize(new java.awt.Dimension(0, 0));
        lblNCC.setPreferredSize(new java.awt.Dimension(70, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(lblNCC, gridBagConstraints);

        lblSĐT.setFont(UIConstants.DEFAULT_FONT);
        lblSĐT.setForeground(UIConstants.TEXT_COLOR);
        lblSĐT.setText("SĐT:");
        lblSĐT.setMaximumSize(new java.awt.Dimension(70, 30));
        lblSĐT.setMinimumSize(new java.awt.Dimension(0, 0));
        lblSĐT.setPreferredSize(new java.awt.Dimension(70, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(lblSĐT, gridBagConstraints);

        lblDiaChi.setFont(UIConstants.DEFAULT_FONT);
        lblDiaChi.setForeground(UIConstants.TEXT_COLOR);
        lblDiaChi.setText("Địa chỉ:");
        lblDiaChi.setMaximumSize(new java.awt.Dimension(70, 30));
        lblDiaChi.setMinimumSize(new java.awt.Dimension(0, 0));
        lblDiaChi.setPreferredSize(new java.awt.Dimension(70, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(lblDiaChi, gridBagConstraints);

        lblEmail.setFont(UIConstants.DEFAULT_FONT);
        lblEmail.setForeground(UIConstants.TEXT_COLOR);
        lblEmail.setText("Email:");
        lblEmail.setMaximumSize(new java.awt.Dimension(70, 30));
        lblEmail.setMinimumSize(new java.awt.Dimension(0, 0));
        lblEmail.setPreferredSize(new java.awt.Dimension(70, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(lblEmail, gridBagConstraints);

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

        txtPhoneNumber.setFont(UIConstants.DEFAULT_FONT);
        txtPhoneNumber.setForeground(UIConstants.TEXT_COLOR);
        txtPhoneNumber.setMaximumSize(new java.awt.Dimension(430, 30));
        txtPhoneNumber.setMinimumSize(new java.awt.Dimension(0, 0));
        txtPhoneNumber.setPreferredSize(UIConstants.TEXTFIELD_SIZE);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.ipadx = 100;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(txtPhoneNumber, gridBagConstraints);

        txtAddress.setFont(UIConstants.DEFAULT_FONT);
        txtAddress.setForeground(UIConstants.TEXT_COLOR);
        txtAddress.setMaximumSize(new java.awt.Dimension(430, 30));
        txtAddress.setMinimumSize(new java.awt.Dimension(0, 0));
        txtAddress.setPreferredSize(UIConstants.TEXTFIELD_SIZE);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.ipadx = 100;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(txtAddress, gridBagConstraints);

        txtEmail.setFont(UIConstants.DEFAULT_FONT);
        txtEmail.setForeground(UIConstants.TEXT_COLOR);
        txtEmail.setMaximumSize(new java.awt.Dimension(430, 30));
        txtEmail.setMinimumSize(new java.awt.Dimension(0, 0));
        txtEmail.setPreferredSize(UIConstants.TEXTFIELD_SIZE);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.ipadx = 100;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnText.add(txtEmail, gridBagConstraints);

        pnBottom.add(pnText, java.awt.BorderLayout.CENTER);

        pnButton.setBackground(UIConstants.PANEL_BG);
        pnButton.setMaximumSize(new java.awt.Dimension(300, 230));
        pnButton.setPreferredSize(new java.awt.Dimension(300, 230));
        pnButton.setLayout(new java.awt.GridBagLayout());

        btnAdd.setBackground(UIConstants.BUTTON_COLOR_BG);
        btnAdd.setFont(UIConstants.DEFAULT_FONT);
        btnAdd.setForeground(UIConstants.TEXT_COLOR);
        btnAdd.setText("Thêm");
        btnAdd.setFocusPainted(false);
        btnAdd.setMaximumSize(new java.awt.Dimension(100, 35));
        btnAdd.setMinimumSize(new java.awt.Dimension(0, 0));
        btnAdd.setPreferredSize(UIConstants.BUTTON_SIZE);
        btnAdd.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnAddMouseClicked(evt);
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
        btnUpdate.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnUpdateMouseClicked(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnButton.add(btnUpdate, gridBagConstraints);

        btnDelete.setBackground(UIConstants.BUTTON_COLOR_BG);
        btnDelete.setFont(UIConstants.DEFAULT_FONT);
        btnDelete.setForeground(UIConstants.TEXT_COLOR);
        btnDelete.setText("Xóa");
        btnDelete.setFocusPainted(false);
        btnDelete.setMaximumSize(new java.awt.Dimension(100, 35));
        btnDelete.setMinimumSize(new java.awt.Dimension(0, 0));
        btnDelete.setPreferredSize(UIConstants.BUTTON_SIZE);
        btnDelete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnDeleteMouseClicked(evt);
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
        btnReload.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnReloadMouseClicked(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnButton.add(btnReload, gridBagConstraints);

        btnSearch.setBackground(UIConstants.BUTTON_COLOR_BG);
        btnSearch.setFont(UIConstants.DEFAULT_FONT);
        btnSearch.setForeground(UIConstants.TEXT_COLOR);
        btnSearch.setText("Tìm kiếm");
        btnSearch.setFocusPainted(false);
        btnSearch.setMaximumSize(new java.awt.Dimension(100, 35));
        btnSearch.setMinimumSize(new java.awt.Dimension(0, 0));
        btnSearch.setPreferredSize(UIConstants.BUTTON_SIZE);
        btnSearch.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnSearchMouseClicked(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.VERTICAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnButton.add(btnSearch, gridBagConstraints);

        pnBottom.add(pnButton, java.awt.BorderLayout.EAST);

        add(pnBottom, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    private void tblSupplierMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSupplierMouseClicked
        int row = tblSupplier.getSelectedRow();
        try {
            if (row == -1) {
                JOptionPane.showMessageDialog(null, "Vui lòng chọn dòng cần xóa");
                return;
            }
        } catch (Exception e) {
        }
        if (row >= 0 && row < supplierList.size()) {
            Supplier s = supplierList.get(row);
            txtName.setText(s.getName());
            txtPhoneNumber.setText(s.getPhone_number());
            txtAddress.setText(s.getAddress());
            txtEmail.setText(s.getEmail());
        }
    }//GEN-LAST:event_tblSupplierMouseClicked

    private void btnAddMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAddMouseClicked
        // TODO add your handling code here:
        String name = txtName.getText().trim();
        String phone = txtPhoneNumber.getText().trim();
        String address = txtAddress.getText().trim();
        String email = txtEmail.getText().trim();

        try {
            if (name.isEmpty() || phone.isEmpty() || address.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Vui lòng nhập đầy đủ thông tin NCC !!!", "Cảnh báo !!!", JOptionPane.NO_OPTION);
                return;
            }

            if (phone.length() != 10) {
                JOptionPane.showMessageDialog(null, "Vui lòng nhập SĐT đủ 10 số", "Thông báo", JOptionPane.ERROR_MESSAGE);
                txtPhoneNumber.requestFocus();
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi không xác định", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Supplier sup = new Supplier(0, name, phone, address, email);
        if (supController.insert(sup)) {
            JOptionPane.showMessageDialog(null, "Thêm NCC thành công !!!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            clear();
            loadTable();
        }
    }//GEN-LAST:event_btnAddMouseClicked

    private void btnUpdateMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnUpdateMouseClicked
        // TODO add your handling code here:
        String name = txtName.getText().trim();
        String phone = txtPhoneNumber.getText().trim();
        String address = txtAddress.getText().trim();
        String email = txtEmail.getText().trim();
        int selectedIndex = tblSupplier.getSelectedRow();
        Supplier s = supplierList.get(selectedIndex);
        int id = s.getsupplierId();
        try {
            if (name.isEmpty() || phone.isEmpty() || address.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Vui lòng nhập đầy đủ thông tin !!!");
                txtName.requestFocus();
                return;
            }

            if (phone.length() != 10) {
                JOptionPane.showMessageDialog(null, "Vui lòng nhập SĐT đủ 10 số");
                txtPhoneNumber.requestFocus();
                return;
            }

            Supplier newSupplier = new Supplier(id, name, phone, address, email);
            int confirm = JOptionPane.showConfirmDialog(null, "Bạn có muốn cập nhật không?", "Xác nhận", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (supController.update(newSupplier)) {
                    JOptionPane.showMessageDialog(null, "Cập nhật thành công!");
                    clear();
                    loadTable();
                } else {
                    JOptionPane.showMessageDialog(null, "Cập nhật thất bại!");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnUpdateMouseClicked

    private void btnReloadMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnReloadMouseClicked
        // TODO add your handling code here:
        clear();
        loadTable();
    }//GEN-LAST:event_btnReloadMouseClicked

    private void btnDeleteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnDeleteMouseClicked
        // TODO add your handling code here:
        int selectedIndex = tblSupplier.getSelectedRow();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn một dòng !!!");
            return;
        }

        Supplier s = supplierList.get(selectedIndex);
        int id = s.getsupplierId();
        int confirm = JOptionPane.showConfirmDialog(null, "Bạn có muốn xóa NCC không?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (supController.delete(id)) {
                JOptionPane.showMessageDialog(null, "Xóa NCC thành công", "Thông Báo", JOptionPane.INFORMATION_MESSAGE);
                clear();
                loadTable();
            }
        }
    }//GEN-LAST:event_btnDeleteMouseClicked

    private void btnSearchMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSearchMouseClicked
        // TODO add your handling code here:

        String keyword = txtName.getText().trim();
        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nhập tên nhà cung cấp để tìm kiếm");
            txtName.requestFocus();
            return;
        }

        List<Supplier> list = supController.searchByName(keyword);
        model = (DefaultTableModel) tblSupplier.getModel();
        model.setRowCount(0);

        for (Supplier s : list) {
            model.addRow(new Object[]{
                s.getName(), s.getPhone_number(), s.getAddress(), s.getEmail()
            });
        }
    }//GEN-LAST:event_btnSearchMouseClicked

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(LoginView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(LoginView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(LoginView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LoginView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new SupplierView().setVisible(true);
            }
        });
    }

    public JButton getBtnAdd() {
        return btnAdd;
    }

    public JButton getBtnDelete() {
        return btnDelete;
    }

    public JButton getBtnUpdate() {
        return btnUpdate;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnReload;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDiaChi;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblNCC;
    private javax.swing.JLabel lblSĐT;
    private javax.swing.JLabel lblTittle;
    private javax.swing.JPanel pnBottom;
    private javax.swing.JPanel pnButton;
    private javax.swing.JPanel pnText;
    private javax.swing.JTable tblSupplier;
    private javax.swing.JTextField txtAddress;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtPhoneNumber;
    // End of variables declaration//GEN-END:variables
}
