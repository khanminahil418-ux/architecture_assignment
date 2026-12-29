/*
 *  complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import controller.DepotController;
import model.ProcessingResult;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Holds the buttons the user interacts with to drive the simulation. */
public class ControlPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final JButton processNextButton = new JButton("Process Next Customer");
    private final JButton endDayButton = new JButton("End Day");

    /**
     * Creates the panel of buttons that drive the simulation. It must
     * contain at least a "Process Next Customer" button, which asks the
     * controller to process the next customer and shows the result in the
     * processing panel, and an "End Day" button, which asks the controller to
     * write the end-of-day report and log file and tells the user (with a
     * dialog) whether this succeeded. Use anonymous ActionListener classes,
     * not lambdas.
     *
     * @param controller      the controller that performs the actions
     * @param processingPanel the panel in which to show each processing result
     */
    public ControlPanel(final DepotController controller, final ProcessingPanel processingPanel) {
        setLayout(new BorderLayout(16, 0));
        UiTheme.applyCard(this);

        JLabel title = new JLabel("Desk actions");
        title.setFont(UiTheme.SECTION);
        title.setForeground(UiTheme.INK);

        JLabel hint = new JLabel("Serve the queue in order, then close the day.");
        hint.setFont(UiTheme.SMALL);
        hint.setForeground(UiTheme.MUTED);

        JPanel labels = new JPanel();
        labels.setOpaque(false);
        labels.setLayout(new BoxLayout(labels, BoxLayout.Y_AXIS));
        labels.add(title);
        labels.add(Box.createVerticalStrut(3));
        labels.add(hint);
        add(labels, BorderLayout.WEST);

        processNextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ProcessingResult result = controller.processNextCustomer();
                processingPanel.showResult(result);
            }
        });

        endDayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    controller.endDay("end_of_day_report.txt", "depot_log.txt");
                    JOptionPane.showMessageDialog(
                            ControlPanel.this,
                            "<html><body style='font-family:Segoe UI;width:280px'>"
                                    + "<b>The day has been closed.</b><br><br>"
                                    + "Report saved to end_of_day_report.txt<br>"
                                    + "Log saved to depot_log.txt</body></html>",
                            "End Day",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                            ControlPanel.this,
                            "<html><body style='font-family:Segoe UI;width:280px'>"
                                    + "<b>The day could not be closed.</b><br><br>"
                                    + UiTheme.escape(ex.getMessage()) + "</body></html>",
                            "End Day Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        UiTheme.stylePrimary(processNextButton);
        UiTheme.styleSecondary(endDayButton);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttons.setOpaque(false);
        buttons.add(endDayButton);
        buttons.add(processNextButton);
        add(buttons, BorderLayout.EAST);
    }
}
