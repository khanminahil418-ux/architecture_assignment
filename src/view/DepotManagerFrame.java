/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import controller.DepotController;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * The main application window. Implements DepotController.DepotListener
 * (the Observer role) so that it is notified, and refreshes its child
 * panels, every time the model changes.
 */
public class DepotManagerFrame extends JFrame implements DepotController.DepotListener {

    private static final long serialVersionUID = 1L;

    private DepotController controller;
    private final ParcelListPanel parcelListPanel = new ParcelListPanel();
    private final CustomerQueuePanel customerQueuePanel = new CustomerQueuePanel();
    private final ProcessingPanel processingPanel = new ProcessingPanel();
    private final JLabel statusLabel = new JLabel(" ");

    /**
     * Creates the main window: registers itself with the controller as a
     * DepotListener, lays out the parcel list, customer queue, processing and
     * control panels, and displays the initial state of the model.
     *
     * @param controller the application's controller
     */
    public DepotManagerFrame(DepotController controller) {
        this.controller = controller;
        this.controller.addListener(this);
        UiTheme.install();

        setTitle("Depot Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UiTheme.CANVAS);
        setContentPane(root);

        root.add(new HeaderBanner(), BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout(14, 14));
        body.setOpaque(false);
        body.setBorder(new EmptyBorder(16, 18, 8, 18));

        JPanel centre = new JPanel(new GridLayout(1, 2, 14, 14));
        centre.setOpaque(false);
        centre.add(parcelListPanel);
        centre.add(customerQueuePanel);

        JPanel south = new JPanel(new BorderLayout(14, 14));
        south.setOpaque(false);
        south.add(processingPanel, BorderLayout.CENTER);
        south.add(new ControlPanel(controller, processingPanel), BorderLayout.SOUTH);

        body.add(centre, BorderLayout.CENTER);
        body.add(south, BorderLayout.SOUTH);
        root.add(body, BorderLayout.CENTER);

        statusLabel.setFont(UiTheme.SMALL);
        statusLabel.setForeground(UiTheme.MUTED);
        statusLabel.setBorder(new EmptyBorder(2, 20, 12, 20));
        statusLabel.setBackground(UiTheme.CANVAS);
        statusLabel.setOpaque(true);
        root.add(statusLabel, BorderLayout.SOUTH);

        onDepotUpdated();

        placeOnScreen();
        setVisible(true);
    }

    /**
     * Called by the controller whenever the model changes: refreshes the
     * parcel list and customer queue panels from the controller's model.
     */
    @Override
    public void onDepotUpdated() {
        parcelListPanel.refresh(controller.getParcelMap());
        customerQueuePanel.refresh(controller.getCustomerQueue());
        int waiting = controller.getParcelMap().getUncollectedParcels().size();
        int queued = controller.getCustomerQueue().size();
        statusLabel.setText(waiting + (waiting == 1 ? " parcel" : " parcels")
                + " waiting for collection      "
                + queued + (queued == 1 ? " customer" : " customers")
                + " in the queue");
    }

    private void placeOnScreen() {
        GraphicsConfiguration config = getGraphicsConfiguration();
        Rectangle screen = config.getBounds();
        Insets insets = Toolkit.getDefaultToolkit().getScreenInsets(config);
        int usableWidth = screen.width - insets.left - insets.right;
        int usableHeight = screen.height - insets.top - insets.bottom;
        int width = Math.min(1080, Math.max(860, usableWidth - 80));
        int height = Math.min(680, Math.max(560, usableHeight - 48));
        setMinimumSize(new Dimension(Math.min(860, usableWidth), Math.min(560, usableHeight)));
        setSize(width, height);
        setLocation(screen.x + insets.left + (usableWidth - width) / 2,
                screen.y + insets.top + (usableHeight - height) / 2);
    }

    private static final class HeaderBanner extends JPanel {

        private static final long serialVersionUID = 1L;

        private HeaderBanner() {
            setLayout(new BorderLayout());
            setPreferredSize(new Dimension(0, 86));
            setBorder(new EmptyBorder(18, 24, 18, 24));
            setOpaque(false);

            JLabel title = new JLabel("Depot Manager");
            title.setFont(UiTheme.TITLE);
            title.setForeground(Color.WHITE);

            JLabel subtitle = new JLabel("Parcel collection desk");
            subtitle.setFont(UiTheme.SUBTITLE);
            subtitle.setForeground(new Color(203, 213, 225));

            JPanel text = new JPanel();
            text.setOpaque(false);
            text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
            text.add(title);
            text.add(Box.createVerticalStrut(4));
            text.add(subtitle);
            add(text, BorderLayout.WEST);

            JLabel mark = new JLabel("COLLECTION");
            mark.setFont(UiTheme.SMALL_BOLD);
            mark.setForeground(UiTheme.GOLD);
            add(mark, BorderLayout.EAST);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setPaint(new GradientPaint(0, 0, UiTheme.NAVY, getWidth(), getHeight(),
                    new Color(18, 78, 112)));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.setColor(UiTheme.GOLD);
            g2.fillRect(0, getHeight() - 4, getWidth(), 4);
            g2.dispose();
        }
    }
}
