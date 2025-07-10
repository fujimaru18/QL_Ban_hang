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
import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import util.Constants.UIConstants;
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
        setBackground(UIConstants.PANEL_BG);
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
            categoryView.getBtnThem().setEnabled(false);
            categoryView.getBtnSua().setEnabled(false);
            categoryView.getBtnXoa().setEnabled(false);
            productView.getBtnThem().setEnabled(false);
            productView.getBtnSua().setEnabled(false);
            productView.getBtnXoa().setEnabled(false);
            supplierView.getBtnAdd().setEnabled(false);
            supplierView.getBtnUpdate().setEnabled(false);
            supplierView.getBtnDelete().setEnabled(false);
        }
    }

    public void initAvatar() {
        ImageIcon icon = new ImageIcon(getClass().getResource("/Images/avatar_2.jpg"));
        Image img = icon.getImage();
        Image scaled = img.getScaledInstance(lblAvatar.getWidth(), lblAvatar.getHeight(), Image.SCALE_SMOOTH);
        lblAvatar.setIcon(new ImageIcon(scaled));
        lblNameUser.setText(currentUser.getFullName());
        lblRole.setText(currentUser.getRole());
    }

    public void initMainPanel() {
        cardLayout = (CardLayout) mainPanel.getLayout();
        JPanel welcomePanel = new JPanel(new BorderLayout());
        welcomePanel.setBorder(UIConstants.PANEL_PADDING);
        welcomePanel.setBackground(UIConstants.PANEL_BG);
        welcomePanel.setPreferredSize(new Dimension(942, 770));
        JPanel panelTren = new JPanel();
        panelTren.setPreferredSize(new Dimension(942, 40)); // Chiều cao cố định

        JLabel lblTitle = new JLabel("TRANG CHỦ", SwingConstants.CENTER);
        lblTitle.setFont(UIConstants.TITLE_FONT);
        lblTitle.setForeground(UIConstants.TEXT_COLOR);
        lblTitle.setBackground(UIConstants.TITLE_COLOR_BG);
        lblTitle.setOpaque(true);
        panelTren.setLayout(new BorderLayout());
        panelTren.add(lblTitle, BorderLayout.CENTER);
        
        JPanel panelDuoi = new JPanel(null); // null layout để định vị ảnh
        panelDuoi.setPreferredSize(new Dimension(942, 730)); // Chiều cao cố định
        ImageIcon icon = new ImageIcon(getClass().getResource("/Images/main.jpg"));
        Image originalImage = icon.getImage();

        panelDuoi.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                int w = panelDuoi.getWidth();
                int h = panelDuoi.getHeight();
                if (w > 0 && h > 0) {
                    panelDuoi.removeAll();

                    Image scaledImage = originalImage.getScaledInstance(w, h, Image.SCALE_SMOOTH);
                    JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));
                    imageLabel.setBounds(0, 0, w, h);
                    panelDuoi.add(imageLabel);
                    panelDuoi.repaint();
                }
            }
        });
        welcomePanel.add(panelTren, BorderLayout.NORTH);
        welcomePanel.add(panelDuoi, BorderLayout.CENTER);

        mainPanel.add(welcomePanel, "Welcome");
        mainPanel.setBackground(UIConstants.PANEL_BG);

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
        pnContent = new javax.swing.JPanel();
        sidePanel = new javax.swing.JPanel();
        lblAvatar = new javax.swing.JLabel();
        lblNameUser = new javax.swing.JLabel();
        btnLogOut = new javax.swing.JButton();
        lblRole = new javax.swing.JLabel();
        mainPanel = new javax.swing.JPanel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu2 = new javax.swing.JMenu();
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
        InvoiceMenu = new javax.swing.JMenu();
        ThongKeMenu = new javax.swing.JMenu();

        jMenu1.setText("jMenu1");

        jMenuItem1.setText("jMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setCursor(UIConstants.SHARED_CURSOR);
        setMinimumSize(new java.awt.Dimension(1000, 800));
        setPreferredSize(new java.awt.Dimension(1100, 800));
        getContentPane().setLayout(new java.awt.FlowLayout());

        pnContent.setLayout(new java.awt.BorderLayout());

        sidePanel.setBackground(UIConstants.PANEL_BG);
        sidePanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        sidePanel.setPreferredSize(new java.awt.Dimension(158, 770));

        lblNameUser.setFont(UIConstants.TITLE_FONT);
        lblNameUser.setForeground(UIConstants.TEXT_COLOR);
        lblNameUser.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNameUser.setText("Tên người dùng");
        lblNameUser.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        btnLogOut.setBackground(UIConstants.BUTTON_COLOR_BG);
        btnLogOut.setFont(UIConstants.DEFAULT_FONT);
        btnLogOut.setForeground(UIConstants.TEXT_COLOR);
        btnLogOut.setText("Đăng xuất");
        btnLogOut.setFocusPainted(false);
        btnLogOut.setMaximumSize(new java.awt.Dimension(100, 23));
        btnLogOut.setMinimumSize(new java.awt.Dimension(0, 0));
        btnLogOut.setPreferredSize(new java.awt.Dimension(100, 35));
        btnLogOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogOutActionPerformed(evt);
            }
        });

        lblRole.setFont(UIConstants.TITLE_FONT);
        lblRole.setForeground(UIConstants.TEXT_COLOR);
        lblRole.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRole.setText("Tên vai trò");
        lblRole.setToolTipText("");

        javax.swing.GroupLayout sidePanelLayout = new javax.swing.GroupLayout(sidePanel);
        sidePanel.setLayout(sidePanelLayout);
        sidePanelLayout.setHorizontalGroup(
            sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidePanelLayout.createSequentialGroup()
                .addComponent(lblAvatar, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(sidePanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(btnLogOut, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(lblNameUser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblRole, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        sidePanelLayout.setVerticalGroup(
            sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidePanelLayout.createSequentialGroup()
                .addComponent(lblAvatar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblRole)
                .addGap(5, 5, 5)
                .addComponent(lblNameUser)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 552, Short.MAX_VALUE)
                .addComponent(btnLogOut, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pnContent.add(sidePanel, java.awt.BorderLayout.WEST);

        mainPanel.setBackground(UIConstants.PANEL_BG);
        mainPanel.setPreferredSize(new java.awt.Dimension(942, 770));
        mainPanel.setLayout(new java.awt.CardLayout());
        pnContent.add(mainPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(pnContent);

        jMenuBar1.setMaximumSize(new java.awt.Dimension(1000, 30));
        jMenuBar1.setPreferredSize(new java.awt.Dimension(1000, 30));

        jMenu2.setText("Trang chủ");
        jMenu2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                HomeMouseClicked(evt);
            }
        });
        jMenuBar1.add(jMenu2);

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
        customerMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                customerMenuMouseClicked(evt);
            }
        });
        jMenuBar1.add(customerMenu);

        InvoiceMenu.setText("Hóa đơn");
        InvoiceMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                InvoiceMenuMouseClicked(evt);
            }
        });
        jMenuBar1.add(InvoiceMenu);

        ThongKeMenu.setText("Thống kê");
        ThongKeMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ThongKeMenuMouseClicked(evt);
            }
        });
        jMenuBar1.add(ThongKeMenu);

        setJMenuBar(jMenuBar1);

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

    private void btnLogOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogOutActionPerformed
        // TODO add your handling code here:
        int confirm = JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn đăng xuất?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginView().setVisible(true);
        }
    }//GEN-LAST:event_btnLogOutActionPerformed

    private void HomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HomeMouseClicked
        // TODO add your handling code here:
        showPanel("Welcome");
    }//GEN-LAST:event_HomeMouseClicked

    private void customerMenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_customerMenuMouseClicked
        customerView.loadData();
        showPanel("Customer");        // TODO add your handling code here:
    }//GEN-LAST:event_customerMenuMouseClicked

    private void InvoiceMenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_InvoiceMenuMouseClicked
        manageInvoiceView.loadData();
        showPanel("HoaDon");
        // TODO add your handling code here:
    }//GEN-LAST:event_InvoiceMenuMouseClicked

    private void ThongKeMenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ThongKeMenuMouseClicked
        showPanel("Thống kê");        // TODO add your handling code here:
    }//GEN-LAST:event_ThongKeMenuMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu InvoiceMenu;
    private javax.swing.JMenu ThongKeMenu;
    private javax.swing.JMenuItem accountItem;
    private javax.swing.JButton btnLogOut;
    private javax.swing.JMenu customerMenu;
    private javax.swing.JMenuItem danhMucItem;
    private javax.swing.JMenuItem donHangItem;
    private javax.swing.JMenuItem importReceiptItem;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JLabel lblAvatar;
    private javax.swing.JLabel lblNameUser;
    private javax.swing.JLabel lblRole;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JMenuItem manageOrderItem;
    private javax.swing.JMenu managementMenu;
    private javax.swing.JPanel pnContent;
    private javax.swing.JMenu productManagementMenu;
    private javax.swing.JMenuItem sanPhamItem;
    private javax.swing.JPanel sidePanel;
    private javax.swing.JMenuItem suppliersItem;
    // End of variables declaration//GEN-END:variables
}
