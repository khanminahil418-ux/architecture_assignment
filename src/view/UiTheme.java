package view;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;

/**
 * Shared colours, type and button painting for the depot desk.
 */
final class UiTheme {

    static final Color NAVY = new Color(15, 39, 68);
    static final Color NAVY_DEEP = new Color(10, 28, 49);
    static final Color TEAL = new Color(14, 116, 144);
    static final Color GOLD = new Color(196, 154, 74);
    static final Color CANVAS = new Color(241, 245, 249);
    static final Color CARD = Color.WHITE;
    static final Color INK = new Color(30, 41, 59);
    static final Color MUTED = new Color(100, 116, 139);
    static final Color LINE = new Color(226, 232, 240);
    static final Color ROW_ALT = new Color(248, 250, 252);
    static final Color SELECT = new Color(224, 242, 254);
    static final Color SUCCESS = new Color(6, 95, 70);
    static final Color SUCCESS_BG = new Color(236, 253, 245);
    static final Color FAIL = new Color(153, 27, 27);
    static final Color FAIL_BG = new Color(254, 242, 242);
    static final Color WARN = new Color(180, 83, 9);

    static final Font TITLE = new Font("Segoe UI", Font.BOLD, 22);
    static final Font SUBTITLE = new Font("Segoe UI", Font.PLAIN, 13);
    static final Font SECTION = new Font("Segoe UI", Font.BOLD, 15);
    static final Font BODY = new Font("Segoe UI", Font.PLAIN, 14);
    static final Font BODY_BOLD = new Font("Segoe UI", Font.BOLD, 14);
    static final Font SMALL = new Font("Segoe UI", Font.PLAIN, 12);
    static final Font SMALL_BOLD = new Font("Segoe UI", Font.BOLD, 11);

    private UiTheme() {
    }

    static void install() {
        UIManager.put("Panel.background", CANVAS);
        UIManager.put("OptionPane.background", CARD);
        UIManager.put("OptionPane.messageForeground", INK);
        UIManager.put("OptionPane.messageFont", BODY);
        UIManager.put("OptionPane.buttonFont", BODY_BOLD);
    }

    static void applyCard(JPanel panel) {
        panel.setBackground(CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LINE),
                new javax.swing.border.EmptyBorder(14, 16, 14, 16)));
    }

    static void stylePrimary(JButton button) {
        styleButton(button, true);
    }

    static void styleSecondary(JButton button) {
        styleButton(button, false);
    }

    private static void styleButton(final JButton button, final boolean primary) {
        button.setFont(BODY_BOLD);
        button.setForeground(primary ? Color.WHITE : NAVY);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setMargin(new Insets(12, 22, 12, 22));
        button.setUI(new BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                AbstractButton b = (AbstractButton) c;
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                ButtonModel model = b.getModel();
                int arc = 10;
                if (primary) {
                    Color fill = NAVY;
                    if (!b.isEnabled()) {
                        fill = new Color(148, 163, 184);
                    } else if (model.isPressed()) {
                        fill = NAVY_DEEP;
                    } else if (model.isRollover()) {
                        fill = new Color(27, 64, 110);
                    }
                    g2.setColor(fill);
                    g2.fillRoundRect(1, 1, c.getWidth() - 2, c.getHeight() - 2, arc, arc);
                } else {
                    Color fill = model.isRollover() ? new Color(240, 249, 255) : CARD;
                    g2.setColor(fill);
                    g2.fillRoundRect(1, 1, c.getWidth() - 2, c.getHeight() - 2, arc, arc);
                    g2.setColor(model.isRollover() ? TEAL : new Color(203, 213, 225));
                    g2.setStroke(new BasicStroke(1.4f));
                    g2.drawRoundRect(1, 1, c.getWidth() - 3, c.getHeight() - 3, arc, arc);
                }
                g2.dispose();
                super.paint(g, c);
            }

            @Override
            protected void paintButtonPressed(Graphics g, AbstractButton b) {
                // fill is handled above
            }
        });
    }

    static String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    static String formatNumber(double value) {
        if (value == Math.rint(value)) {
            return String.valueOf((long) value);
        }
        return String.format("%.1f", value);
    }
}
