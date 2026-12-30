/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import model.Parcel;
import model.ParcelMap;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

/** Displays the list of parcels still awaiting collection. */
public class ParcelListPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> parcelList = new JList<>(listModel);
    private final JLabel countLabel = new JLabel(" ");
    private final JLabel emptyLabel = new JLabel("No parcels are waiting for collection.", SwingConstants.CENTER);
    private final CardLayout cards = new CardLayout();
    private final JPanel stack = new JPanel(cards);

    /**
     * Creates the panel that lists the parcels awaiting collection.
     */
    public ParcelListPanel() {
        setLayout(new BorderLayout(0, 10));
        UiTheme.applyCard(this);

        JLabel title = new JLabel("Parcels awaiting collection");
        title.setFont(UiTheme.SECTION);
        title.setForeground(UiTheme.INK);
        countLabel.setFont(UiTheme.SMALL);
        countLabel.setForeground(UiTheme.MUTED);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(title, BorderLayout.WEST);
        header.add(countLabel, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        parcelList.setBackground(UiTheme.CARD);
        parcelList.setSelectionBackground(UiTheme.SELECT);
        parcelList.setSelectionForeground(UiTheme.INK);
        parcelList.setFixedCellHeight(76);
        parcelList.setCellRenderer(new ParcelRenderer());
        parcelList.setVisibleRowCount(10);

        JScrollPane scroll = new JScrollPane(parcelList);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(UiTheme.CARD);

        emptyLabel.setFont(UiTheme.BODY);
        emptyLabel.setForeground(UiTheme.MUTED);

        stack.setOpaque(false);
        stack.add(scroll, "list");
        stack.add(emptyLabel, "empty");
        add(stack, BorderLayout.CENTER);
    }

    /**
     * Redisplays the uncollected parcels in the given ParcelMap, longest
     * waiting first (see ParcelMap.getUncollectedSortedByDaysInDepot).
     *
     * @param parcelMap the parcels to display
     */
    public void refresh(ParcelMap parcelMap) {
        listModel.clear();
        if (parcelMap == null) {
            countLabel.setText(" ");
            cards.show(stack, "empty");
            return;
        }
        List<Parcel> parcels = parcelMap.getUncollectedSortedByDaysInDepot();
        for (int i = 0; i < parcels.size(); i++) {
            Parcel parcel = parcels.get(i);
            listModel.addElement(parcel.getId()
                    + "\t" + UiTheme.formatNumber(parcel.getWeight()) + " kg"
                    + "\t" + UiTheme.formatNumber(parcel.getLength())
                    + " × " + UiTheme.formatNumber(parcel.getWidth())
                    + " × " + UiTheme.formatNumber(parcel.getHeight())
                    + "\t" + parcel.getDaysInDepot());
        }
        int count = parcels.size();
        countLabel.setText(count == 0 ? "None waiting" : count + " waiting");
        cards.show(stack, count == 0 ? "empty" : "list");
    }

    private static final class ParcelRenderer extends DefaultListCellRenderer {

        private static final long serialVersionUID = 1L;

        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                      boolean isSelected, boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus);
            label.setBorder(new EmptyBorder(8, 8, 8, 8));
            label.setOpaque(true);
            if (!isSelected) {
                label.setBackground(index % 2 == 0 ? UiTheme.CARD : UiTheme.ROW_ALT);
            }
            String[] parts = value == null ? new String[0] : value.toString().split("\t", -1);
            String id = parts.length > 0 ? parts[0] : "";
            String weight = parts.length > 1 ? parts[1] : "";
            String size = parts.length > 2 ? parts[2] : "";
            int days = 0;
            if (parts.length > 3) {
                try {
                    days = Integer.parseInt(parts[3]);
                } catch (NumberFormatException ignored) {
                    days = 0;
                }
            }
            String dayWord = days == 1 ? "day" : "days";
            String dayColor = days >= 7 ? "#B45309" : "#64748B";
            String ink = isSelected ? "#0F2744" : "#1E293B";
            label.setText("<html><div style='font-family:Segoe UI;color:" + ink + "'>"
                    + "<b>" + UiTheme.escape(id) + "</b>"
                    + "&nbsp;&nbsp;<span style='color:#64748B'>" + UiTheme.escape(weight) + "</span><br>"
                    + "<span style='color:#64748B'>" + UiTheme.escape(size) + "</span>"
                    + "&nbsp;&nbsp;<span style='color:" + dayColor + "'>"
                    + days + " " + dayWord + " in depot</span>"
                    + "</div></html>");
            return label;
        }
    }
}
