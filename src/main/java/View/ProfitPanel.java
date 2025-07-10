package View;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import util.Constants.UIConstants;

public class ProfitPanel extends JPanel {

    private JLabel lblFrom, lblTo;
    private JTextField txtFrom, txtTo;
    private JComboBox<String> cboGran;
    private JButton btnStat;
    private JTable tblResult;
    private JLabel lblTotal;
    private DefaultTableModel tableModel;

    public ProfitPanel() {
        setLayout(new BorderLayout());

        JPanel topWrapper = new JPanel();
        topWrapper.setLayout(new BoxLayout(topWrapper, BoxLayout.Y_AXIS));

        JPanel line1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        line1.add(new JLabel("Thống kê theo:"));
        cboGran = new JComboBox<>(new String[]{"Ngày", "Tháng", "Năm"});
        line1.add(cboGran);
        topWrapper.add(line1);

        JPanel line2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lblFrom = new JLabel("Từ:");
        txtFrom = new JTextField(10);
        line2.add(lblFrom);
        line2.add(txtFrom);

        lblTo = new JLabel("Đến:");
        txtTo = new JTextField(10);
        line2.add(lblTo);
        line2.add(txtTo);

        btnStat = new JButton("Thống kê");
        btnStat.setBackground(UIConstants.BUTTON_COLOR_BG);
        btnStat.setForeground(UIConstants.TEXT_COLOR);
        btnStat.setFocusPainted(false);
        btnStat.setFont(UIConstants.DEFAULT_FONT);
        btnStat.setMaximumSize(UIConstants.BUTTON_SIZE);
        btnStat.setAlignmentX(Component.CENTER_ALIGNMENT);

        line2.add(btnStat);

        topWrapper.add(line2);
        add(topWrapper, BorderLayout.NORTH);
        String[] columns = {"Thời gian", "Doanh thu", "Giá vốn", "Lợi nhuận"};
        tableModel = new DefaultTableModel(columns, 0);
        tblResult = new JTable(tableModel) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblResult.getTableHeader().setReorderingAllowed(false);
        tblResult.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblResult.setFont(UIConstants.DEFAULT_FONT);
        tblResult.setRowHeight(UIConstants.TABLE_ROW_HEIGHT);
        tblResult.getTableHeader().setFont(UIConstants.DEFAULT_FONT);
        tblResult.getTableHeader().setBackground(UIConstants.TABLE_HEADER_BG);
        add(new JScrollPane(tblResult), BorderLayout.CENTER);

        lblTotal = new JLabel("Tổng lợi nhuận: 0 VND");
        lblTotal.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        add(lblTotal, BorderLayout.SOUTH);

        cboGran.addActionListener(e -> updateInputHint());
        updateInputHint();
    }

    private void updateInputHint() {
        String gran = (String) cboGran.getSelectedItem();
        switch (gran) {
            case "Ngày" -> {
                lblFrom.setText("Từ (yyyy-MM-dd):");
                lblTo.setVisible(true);
                txtTo.setVisible(true);
                lblTo.setText("Đến:");
            }
            case "Tháng" -> {
                lblFrom.setText("Tháng/Năm (MM/yyyy):");
                lblTo.setVisible(false);
                txtTo.setVisible(false);
            }
            case "Năm" -> {
                lblFrom.setText("Năm (yyyy):");
                lblTo.setVisible(false);
                txtTo.setVisible(false);
            }
        }
    }

    public JTextField getTxtFrom() {
        return txtFrom;
    }

    public JTextField getTxtTo() {
        return txtTo;
    }

    public JComboBox<String> getCboGran() {
        return cboGran;
    }

    public JButton getBtnStat() {
        return btnStat;
    }

    public JTable getTblResult() {
        return tblResult;
    }

    public JLabel getLblTotal() {
        return lblTotal;
    }
}
