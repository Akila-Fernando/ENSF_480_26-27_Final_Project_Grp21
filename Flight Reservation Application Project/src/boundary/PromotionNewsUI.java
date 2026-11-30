package boundary;

import control.PromotionController;
import entity.Promotion;

import java.awt.BorderLayout;
import java.time.format.DateTimeFormatter;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

@SuppressWarnings("serial")
public class PromotionNewsUI extends JPanel {
    // Show this month's promotion news
    public PromotionNewsUI(PromotionController promotions) {
        super(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        String[] columns = {"Offer", "Details", "Posted"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        DateTimeFormatter postedDate = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        for (Promotion promotion : promotions.getMonthlyPromotion()) {
            model.addRow(new Object[]{
                promotion.getTitle(),
                promotion.getDescription(),
                promotion.getDatePosted().format(postedDate)
            });
        }

        JTable table = new JTable(model);
        table.setFillsViewportHeight(true);
        table.getColumnModel().getColumn(1).setPreferredWidth(430);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }
}
