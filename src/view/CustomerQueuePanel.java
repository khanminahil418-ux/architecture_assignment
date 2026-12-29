/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import model.Customer;
import model.CustomerQueue;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

/** Displays the current queue of customers waiting to be served. */
public class CustomerQueuePanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> queueList = new JList<>(listModel);
    private final JLabel countLabel = new JLabel(" ");
    private final JLabel emptyLabel = new JLabel("The customer queue is empty.", SwingConstants.CENTER);
    private final CardLayout cards = new CardLayout();
    private final JPanel stack = new JPanel(cards);

    /**
     * Creates the panel that lists the customers waiting in the queue.
     */
    public CustomerQueuePanel() {
        setLayout(new BorderLayout(0, 10));
        UiTheme.applyCard(this);

        JLabel title = new JLabel("Customer queue");
        title.setFont(UiTheme.SECTION);
        title.setForeground(UiTheme.INK);
        countLabel.setFont(UiTheme.SMALL);
        countLabel.setForeground(UiTheme.MUTED);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(title, BorderLayout.WEST);
        header.add(countLabel, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        queueList.setBackground(UiTheme.CARD);
        queueList.setSelectionBackground(UiTheme.SELECT);
        queueList.setSelectionForeground(UiTheme.INK);
        queueList.setFixedCellHeight(76);
        queueList.setCellRenderer(new CustomerRenderer());
        queueList.setVisibleRowCount(10);

        JScrollPane scroll = new JScrollPane(queueList);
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
     * Redisplays the queue so that it matches the current contents of the
     * given CustomerQueue, in queue order.
     *
     * @param customerQueue the queue to display
     */
    public void refresh(CustomerQueue customerQueue) {
        listModel.clear();
        if (customerQueue == null) {
            countLabel.setText(" ");
            cards.show(stack, "empty");
            return;
        }
        List<Customer> customers = customerQueue.getQueueSnapshot();
        for (int i = 0; i < customers.size(); i++) {
            Customer customer = customers.get(i);
            listModel.addElement(customer.getSequenceNumber()
                    + "\t" + customer.getName()
                    + "\t" + customer.getParcelId());
        }
        int count = customers.size();
        countLabel.setText(count == 0 ? "Queue clear" : count + " waiting");
        cards.show(stack, count == 0 ? "empty" : "list");
    }

    private static final class CustomerRenderer extends DefaultListCellRenderer {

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
            String sequence = parts.length > 0 ? parts[0] : "";
            String name = parts.length > 1 ? parts[1] : "";
            String parcelId = parts.length > 2 ? parts[2] : "";
            String next = index == 0
                    ? "&nbsp;&nbsp;<span style='color:#0E7490;font-size:11px'><b>NEXT</b></span>"
                    : "";
            String ink = isSelected ? "#0F2744" : "#1E293B";
            label.setText("<html><div style='font-family:Segoe UI;color:" + ink + "'>"
                    + "<span style='color:#0E7490'><b>#" + UiTheme.escape(sequence) + "</b></span>"
                    + "&nbsp;&nbsp;<b>" + UiTheme.escape(name) + "</b>"
                    + next + "<br>"
                    + "<span style='color:#64748B'>Collecting parcel "
                    + UiTheme.escape(parcelId) + "</span>"
                    + "</div></html>");
            return label;
        }
    }
}
