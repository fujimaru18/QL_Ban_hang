package View;

import Controller.LowStockController;
import Controller.ProfitController;
import javax.swing.JTabbedPane;

import DAO.ProfitDAO;
import DAO.ProductDAO;
import java.sql.SQLException;
import javax.swing.JPanel;
import javax.swing.JOptionPane;

public class ThongKeView extends JPanel {

    private JTabbedPane tabbedPane;

    public ThongKeView() {
        initUI();
    }

    private void initUI() {
        tabbedPane = new JTabbedPane();

        try {
            LowStockPanel lowStockPanel = new LowStockPanel();
            new LowStockController(lowStockPanel, new ProductDAO());
            tabbedPane.addTab("Tồn kho thấp", lowStockPanel);

            ProfitPanel profitPanel = new ProfitPanel();
            new ProfitController(profitPanel, new ProfitDAO());
            tabbedPane.addTab("Lợi nhuận", profitPanel);

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi kết nối CSDL: " + e.getMessage());
        }

        this.setLayout(new java.awt.BorderLayout());
        this.add(tabbedPane, java.awt.BorderLayout.CENTER);
    }
}
