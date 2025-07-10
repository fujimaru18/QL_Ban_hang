package View;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import util.Constants.UIConstants;

public class LowStockPanel extends JPanel {

    private final JTable tblProducts;
    private final DefaultTableModel tableModel;
    private final JTextField txtThreshold;
    private final JButton btnFilter;

    public LowStockPanel() {
        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.add(new JLabel("Ngưỡng tồn kho (<):"));
        txtThreshold = new JTextField("10", 5);
        txtThreshold.setFont(UIConstants.DEFAULT_FONT);
        txtThreshold.setPreferredSize(UIConstants.TEXTFIELD_SIZE);
        btnFilter = new JButton("Lọc");
        btnFilter.setBackground(UIConstants.BUTTON_COLOR_BG);
        btnFilter.setForeground(UIConstants.TEXT_COLOR);
        btnFilter.setFocusPainted(false);
        btnFilter.setFont(UIConstants.DEFAULT_FONT);
        btnFilter.setMaximumSize(UIConstants.BUTTON_SIZE);
        btnFilter.setAlignmentX(Component.CENTER_ALIGNMENT);
        top.add(txtThreshold);
        top.add(btnFilter);

        String[] cols = {"Mã", "Tên sản phẩm", "Số lượng"};
        tableModel = new DefaultTableModel(cols, 0);
        tblProducts = new JTable(tableModel) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblProducts.getTableHeader().setReorderingAllowed(false);
        tblProducts.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblProducts.setFont(UIConstants.DEFAULT_FONT);
        tblProducts.setRowHeight(UIConstants.TABLE_ROW_HEIGHT);
        tblProducts.getTableHeader().setFont(UIConstants.DEFAULT_FONT);
        tblProducts.getTableHeader().setBackground(UIConstants.TABLE_HEADER_BG);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(tblProducts), BorderLayout.CENTER);
    }

    public JTextField getTxtThreshold() {
        return txtThreshold;
    }

    public JButton getBtnFilter() {
        return btnFilter;
    }

    public JTable getTblProducts() {
        return tblProducts;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }
}
