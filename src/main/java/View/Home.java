package View;

import Controller.CategoryController;
import Controller.CustomerController;
import Controller.ImportReceiptController;
import Controller.InvoiceController;
import Controller.InvoiceDetailController;
import Controller.LowStockController;
import Controller.ManageInvoiceController;
import Controller.ManageOrderController;
import Controller.OrderController;
import Controller.ProductController;
import Controller.ProfitController;
import Controller.SupplierController;
import Controller.UserAccountController;
import DAO.OrderDAO;
import Model.User;
import Service.InvoiceService;
import Service.OrderService;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Font;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import view.UserAccountView;

public class Home extends javax.swing.JFrame {

    private CardLayout cardLayout;
    private User currentUser;
    // Khai báo view & controller
    private UserAccountView userAccountView;
    private CategoryView categoryView;
    private ProductView productView;
    private SupplierView supplierView;
    private OrderView orderView;
    private ManageOrderView manageOrderView;
    private ManageCustomerView customerView;
    private ManageInvoiceView manageInvoiceView;
    private InvoiceDetail invoiceDetailView;
    private InvoiceView invoiceView;
    private ImportReceiptView ImportReceiptView;
    private LowStockPanel lowStockPanel;
    private ProfitPanel profitPanel;
    private ThongKeView thongKeView;

    private UserAccountController userAccountController;
    private CategoryController categoryController;
    private ProductController productController;
    private SupplierController supplierController;
    private OrderController orderController;
    private ManageOrderController manageOrderController;
    private CustomerController customerController;
    private ManageInvoiceController manageInvoiceController;
    private InvoiceDetailController invoiceDetailController;
    private InvoiceController invoiceController;
    private ImportReceiptController importReceiptController;
    private LowStockController lowStockController;
    private ProfitController profitController;
    private OrderDAO orderDAO;

    public Home(User user) {
        this.currentUser = user;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setUndecorated(true);
        initComponents();
        setLocationRelativeTo(null);
        initAvatar();
        orderDAO = new OrderDAO();
        initMainPanel();
        phanQuyen();
    }

    public void showPanel(String panelName) {
        cardLayout.show(mainPanel, panelName);
    }

    public void phanQuyen() {
        if (!"Admin".equalsIgnoreCase(currentUser.getRole())) {
            accountItem.setEnabled(false);
        }
    }

    public void initAvatar() {
        ImageIcon icon = new ImageIcon(getClass().getResource("/Images/avatar_2.jpg"));
        Image img = icon.getImage();
        Image scaled = img.getScaledInstance(lblAvatar.getWidth(), lblAvatar.getHeight(), Image.SCALE_SMOOTH);
        lblAvatar.setIcon(new ImageIcon(scaled));
        lblNameUser.setText(currentUser.getFullName());
    }

    public void initMainPanel() {
        cardLayout = (CardLayout) mainPanel.getLayout();
        JPanel welcomePanel = new JPanel(new BorderLayout());
        JLabel welcomeLabel = new JLabel("Chào mừng đến với hệ thống quản lý", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        welcomePanel.add(welcomeLabel, BorderLayout.CENTER);
        mainPanel.add(welcomePanel, "welcome");

        userAccountView = new UserAccountView();
        categoryView = new CategoryView();
        supplierView = new SupplierView();
        productView = new ProductView();
        orderView = new OrderView();
        manageOrderView = new ManageOrderView();
        customerView = new ManageCustomerView();
        manageInvoiceView = new ManageInvoiceView();
        invoiceDetailView = new InvoiceDetail();
        ImportReceiptView = new ImportReceiptView(currentUser);
        lowStockPanel = new LowStockPanel();
        profitPanel = new ProfitPanel();
        thongKeView = new ThongKeView();

        userAccountController = new UserAccountController();
        importReceiptController = new ImportReceiptController(ImportReceiptView);
        categoryController = new CategoryController(categoryView);
        productController = new ProductController(productView);
        categoryController.setProductController(productController);
        OrderService orderService = new OrderService();
        orderController = new OrderController(orderView, orderService, this);
        manageOrderController = new ManageOrderController(manageOrderView, orderView, this);
        customerController = new CustomerController(customerView, this);
        manageInvoiceController = new ManageInvoiceController(manageInvoiceView, invoiceDetailView, this);
        invoiceDetailController = new InvoiceDetailController(invoiceDetailView, this);

        mainPanel.add(userAccountView, "QuanLyTaiKhoan");
        mainPanel.add(categoryView, "DanhMuc");
        mainPanel.add(ImportReceiptView, "Phiếu nhập hàng");
        mainPanel.add(lowStockPanel, "Tồn kho");
        mainPanel.add(profitPanel, "Lợi nhuận");
        mainPanel.add(thongKeView, "Thống kê");
        mainPanel.add(productView, "SanPham");
        mainPanel.add(supplierView, "NhaCungCap");
        mainPanel.add(orderView, "Order");
        mainPanel.add(manageOrderView, "ManageOrder");
        mainPanel.add(customerView, "Customer");
        mainPanel.add(manageInvoiceView, "HoaDon");
        mainPanel.add(invoiceDetailView, "InvoiceDetail");
    }

    public void showInvoiceView(int orderId) {
        InvoiceView invoiceView = new InvoiceView(orderId);
        InvoiceService invoiceService = new InvoiceService();
        InvoiceController invoiceController = new InvoiceController(invoiceView, invoiceService, orderId);

        String panelKey = "Invoice_" + orderId;

        mainPanel.add(invoiceView, panelKey);
        cardLayout.show(mainPanel, panelKey);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenu1 = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        sidePanel = new javax.swing.JPanel();
        lblAvatar = new javax.swing.JLabel();
        lblNameUser = new javax.swing.JLabel();
        btnLogOut = new javax.swing.JButton();
        mainPanel = new javax.swing.JPanel();
        jMenuBar1 = new javax.swing.JMenuBar();
        managementMenu = new javax.swing.JMenu();
        danhMucItem = new javax.swing.JMenuItem();
        suppliersItem = new javax.swing.JMenuItem();
        sanPhamItem = new javax.swing.JMenuItem();
        accountItem = new javax.swing.JMenuItem();
        productManagementMenu = new javax.swing.JMenu();
        manageOrderItem = new javax.swing.JMenuItem();
        importReceiptItem = new javax.swing.JMenuItem();
        donHangItem = new javax.swing.JMenuItem();
        customerMenu = new javax.swing.JMenu();
        customerItem = new javax.swing.JMenuItem();
        InvoiceMenu = new javax.swing.JMenu();
        hoaDonItem = new javax.swing.JMenuItem();
        ThongKeMenu = new javax.swing.JMenu();
        ThongKeItem = new javax.swing.JMenuItem();

        jMenu1.setText("jMenu1");

        jMenuItem1.setText("jMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1000, 800));

        sidePanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblNameUser.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNameUser.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNameUser.setText("Tên người dùng");
        lblNameUser.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        btnLogOut.setText("Đăng xuất");
        btnLogOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogOutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout sidePanelLayout = new javax.swing.GroupLayout(sidePanel);
        sidePanel.setLayout(sidePanelLayout);
        sidePanelLayout.setHorizontalGroup(
            sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidePanelLayout.createSequentialGroup()
                .addGroup(sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAvatar, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNameUser, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(sidePanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(btnLogOut)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        sidePanelLayout.setVerticalGroup(
            sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidePanelLayout.createSequentialGroup()
                .addComponent(lblAvatar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblNameUser)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 584, Short.MAX_VALUE)
                .addComponent(btnLogOut)
                .addContainerGap())
        );

        mainPanel.setLayout(new java.awt.CardLayout());

        managementMenu.setText("Quản lý");

        danhMucItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_1, java.awt.event.InputEvent.ALT_DOWN_MASK));
        danhMucItem.setText("Danh mục");
        danhMucItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                danhMucItemActionPerformed(evt);
            }
        });
        managementMenu.add(danhMucItem);

        suppliersItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_2, java.awt.event.InputEvent.ALT_DOWN_MASK));
        suppliersItem.setText("Nhà cung cấp");
        suppliersItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                suppliersItemActionPerformed(evt);
            }
        });
        managementMenu.add(suppliersItem);

        sanPhamItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_3, java.awt.event.InputEvent.ALT_DOWN_MASK));
        sanPhamItem.setText("Sản phẩm");
        sanPhamItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sanPhamItemActionPerformed(evt);
            }
        });
        managementMenu.add(sanPhamItem);

        accountItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_4, java.awt.event.InputEvent.ALT_DOWN_MASK));
        accountItem.setText("Tài khoản");
        accountItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                accountItemActionPerformed(evt);
            }
        });
        managementMenu.add(accountItem);

        jMenuBar1.add(managementMenu);

        productManagementMenu.setText("QL Hàng hóa");

        manageOrderItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_5, java.awt.event.InputEvent.ALT_DOWN_MASK));
        manageOrderItem.setText("Ds Đơn hàng");
        manageOrderItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                manageOrderItemActionPerformed(evt);
            }
        });
        productManagementMenu.add(manageOrderItem);

        importReceiptItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_6, java.awt.event.InputEvent.ALT_DOWN_MASK));
        importReceiptItem.setText("Phiếu nhập hàng");
        importReceiptItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                importReceiptItemActionPerformed(evt);
            }
        });
        productManagementMenu.add(importReceiptItem);

        donHangItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_7, java.awt.event.InputEvent.ALT_DOWN_MASK));
        donHangItem.setText("Đơn hàng");
        donHangItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                donHangItemActionPerformed(evt);
            }
        });
        productManagementMenu.add(donHangItem);

        jMenuBar1.add(productManagementMenu);

        customerMenu.setText("Khách hàng");

        customerItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_8, java.awt.event.InputEvent.ALT_DOWN_MASK));
        customerItem.setText("Danh sách");
        customerItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                customerItemActionPerformed(evt);
            }
        });
        customerMenu.add(customerItem);

        jMenuBar1.add(customerMenu);

        InvoiceMenu.setText("Hóa đơn");

        hoaDonItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_9, java.awt.event.InputEvent.ALT_DOWN_MASK));
        hoaDonItem.setText("Lịch sử hóa đơn");
        hoaDonItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hoaDonItemActionPerformed(evt);
            }
        });
        InvoiceMenu.add(hoaDonItem);

        jMenuBar1.add(InvoiceMenu);

        ThongKeMenu.setText("Thống kê");

        ThongKeItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_0, java.awt.event.InputEvent.ALT_DOWN_MASK));
        ThongKeItem.setText("Thống kê");
        ThongKeItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ThongKeItemActionPerformed(evt);
            }
        });
        ThongKeMenu.add(ThongKeItem);

        jMenuBar1.add(ThongKeMenu);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(sidePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 1000, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(sidePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void suppliersItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_suppliersItemActionPerformed
        // TODO add your handling code here:
        cardLayout.show(mainPanel, "NhaCungCap");
    }//GEN-LAST:event_suppliersItemActionPerformed

    private void accountItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_accountItemActionPerformed
        // TODO add your handling code here:
        cardLayout.show(mainPanel, "QuanLyTaiKhoan");
    }//GEN-LAST:event_accountItemActionPerformed

    private void danhMucItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_danhMucItemActionPerformed
        // TODO add your handling code here:
        showPanel("DanhMuc");
    }//GEN-LAST:event_danhMucItemActionPerformed

    private void sanPhamItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sanPhamItemActionPerformed
        // TODO add your handling code here:

        showPanel("SanPham");
    }//GEN-LAST:event_sanPhamItemActionPerformed

    private void manageOrderItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_manageOrderItemActionPerformed
        // TODO add your handling code here:
        manageOrderView.loadOrderData(orderDAO.getAll());
        showPanel("ManageOrder");

    }//GEN-LAST:event_manageOrderItemActionPerformed

    private void importReceiptItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_importReceiptItemActionPerformed
        // TODO add your handling code here:
        ImportReceiptView.loadData();
        showPanel("Phiếu nhập hàng");
    }//GEN-LAST:event_importReceiptItemActionPerformed

    private void donHangItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_donHangItemActionPerformed
        // TODO add your handling code here:
        orderView.setCbCate();
        orderView.clearForm();
        showPanel("Order");
    }//GEN-LAST:event_donHangItemActionPerformed

    private void customerItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_customerItemActionPerformed
        // TODO add your handling code here:
        customerView.loadData();
        showPanel("Customer");
    }//GEN-LAST:event_customerItemActionPerformed

    private void hoaDonItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hoaDonItemActionPerformed
        // TODO add your handling code here:
        manageInvoiceView.loadData();
        showPanel("HoaDon");
    }//GEN-LAST:event_hoaDonItemActionPerformed

    private void ThongKeItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ThongKeItemActionPerformed
        // TODO add your handling code here:
        showPanel("Thống kê");
    }//GEN-LAST:event_ThongKeItemActionPerformed

    private void btnLogOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogOutActionPerformed
        // TODO add your handling code here:
        int confirm = JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn đăng xuất?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginView().setVisible(true);
        }
    }//GEN-LAST:event_btnLogOutActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu InvoiceMenu;
    private javax.swing.JMenuItem ThongKeItem;
    private javax.swing.JMenu ThongKeMenu;
    private javax.swing.JMenuItem accountItem;
    private javax.swing.JButton btnLogOut;
    private javax.swing.JMenuItem customerItem;
    private javax.swing.JMenu customerMenu;
    private javax.swing.JMenuItem danhMucItem;
    private javax.swing.JMenuItem donHangItem;
    private javax.swing.JMenuItem hoaDonItem;
    private javax.swing.JMenuItem importReceiptItem;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JLabel lblAvatar;
    private javax.swing.JLabel lblNameUser;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JMenuItem manageOrderItem;
    private javax.swing.JMenu managementMenu;
    private javax.swing.JMenu productManagementMenu;
    private javax.swing.JMenuItem sanPhamItem;
    private javax.swing.JPanel sidePanel;
    private javax.swing.JMenuItem suppliersItem;
    // End of variables declaration//GEN-END:variables
}
