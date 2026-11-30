package boundary;

import control.PromotionController;
import entity.Promotion;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

@SuppressWarnings("serial")
public class PromotionNewsUI extends JPanel {
    private static final Color NAVY = new Color(30, 60, 90);
    private static final DateTimeFormatter POSTED_DATE =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public PromotionNewsUI(PromotionController promotions) {
        super(new BorderLayout(0, 12));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        ImageIcon banner = new ImageIcon("images/promotions-banner.jpg");
        if (banner.getIconWidth() > 0 && banner.getIconHeight() > 0) {
            add(createBanner(banner), BorderLayout.NORTH);
        }

        JPanel offers = new JPanel();
        offers.setLayout(new BoxLayout(offers, BoxLayout.Y_AXIS));

        List<Promotion> monthlyOffers = promotions.getMonthlyPromotion();
        if (monthlyOffers.isEmpty()) {
            offers.add(new JLabel("No promotions are available this month."));
        }

        for (Promotion promotion : monthlyOffers) {
            if (offers.getComponentCount() > 0) {
                offers.add(Box.createVerticalStrut(10));
            }
            offers.add(createOfferCard(promotion));
        }

        JPanel content = new JPanel(new BorderLayout());
        content.add(offers, BorderLayout.NORTH);
        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createOfferCard(Promotion promotion) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(214, 224, 234)),
                BorderFactory.createEmptyBorder(14, 16, 14, 16)));

        JLabel title = new JLabel(promotion.getTitle());
        title.setForeground(NAVY);
        title.setFont(title.getFont().deriveFont(java.awt.Font.BOLD, 20f));

        JTextArea description = new JTextArea(promotion.getDescription());
        description.setFont(new JLabel().getFont());
        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        description.setEditable(false);
        description.setOpaque(false);

        JLabel date = new JLabel("Posted " + promotion.getDatePosted().format(POSTED_DATE));
        date.setForeground(new Color(78, 94, 112));

        card.add(title, BorderLayout.NORTH);
        card.add(description, BorderLayout.CENTER);
        card.add(date, BorderLayout.SOUTH);
        return card;
    }

    // Crop the banner to fill its space without stretching it
    private JPanel createBanner(ImageIcon banner) {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics);
                double scale = Math.max((double) getWidth() / banner.getIconWidth(),
                        (double) getHeight() / banner.getIconHeight());
                int width = (int) Math.ceil(banner.getIconWidth() * scale);
                int height = (int) Math.ceil(banner.getIconHeight() * scale);

                Graphics2D imageGraphics = (Graphics2D) graphics.create();
                imageGraphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                        RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                imageGraphics.drawImage(banner.getImage(), (getWidth() - width) / 2,
                        (getHeight() - height) / 2, width, height, this);
                imageGraphics.dispose();
            }
        };
        panel.setPreferredSize(new Dimension(0, 150));
        return panel;
    }
}
