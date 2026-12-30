/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import model.ProcessingResult;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/** Displays details of the parcel most recently processed by the worker. */
public class ProcessingPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final JTextArea detailsArea = new JTextArea(3, 24);
    private final JLabel statusLabel = new JLabel("STANDBY");

    /**
     * Creates the panel that shows the outcome of the most recent
     * processing of a customer.
     */
    public ProcessingPanel() {
        setLayout(new BorderLayout(0, 8));
        UiTheme.applyCard(this);

        JLabel title = new JLabel("Last processing result");
        title.setFont(UiTheme.SECTION);
        title.setForeground(UiTheme.INK);

        statusLabel.setFont(UiTheme.SMALL_BOLD);
        statusLabel.setForeground(UiTheme.MUTED);
        statusLabel.setOpaque(true);
        statusLabel.setBackground(UiTheme.ROW_ALT);
        statusLabel.setBorder(new EmptyBorder(4, 10, 4, 10));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(title, BorderLayout.WEST);
        header.add(statusLabel, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        detailsArea.setEditable(false);
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        detailsArea.setFont(UiTheme.BODY);
        detailsArea.setForeground(UiTheme.INK);
        detailsArea.setBackground(UiTheme.ROW_ALT);
        detailsArea.setBorder(new EmptyBorder(10, 12, 10, 12));
        detailsArea.setText("Process the next customer to record a collection.");

        JScrollPane scroll = new JScrollPane(detailsArea);
        scroll.setBorder(BorderFactory.createLineBorder(UiTheme.LINE));
        scroll.getViewport().setBackground(UiTheme.ROW_ALT);
        add(scroll, BorderLayout.CENTER);
    }

    /**
     * Shows the given result: for a successful result, the customer's name,
     * the parcel ID and the fee; for a failed result, the failure message.
     * A null result clears the display.
     *
     * @param result the result to show (may be null)
     */
    public void showResult(ProcessingResult result) {
        if (result == null) {
            detailsArea.setText("");
            detailsArea.setBackground(UiTheme.ROW_ALT);
            detailsArea.setForeground(UiTheme.INK);
            statusLabel.setText("STANDBY");
            statusLabel.setForeground(UiTheme.MUTED);
            statusLabel.setBackground(UiTheme.ROW_ALT);
            return;
        }
        if (result.isSuccess()) {
            statusLabel.setText("COLLECTED");
            statusLabel.setForeground(UiTheme.SUCCESS);
            statusLabel.setBackground(UiTheme.SUCCESS_BG);
            detailsArea.setBackground(UiTheme.SUCCESS_BG);
            detailsArea.setForeground(UiTheme.SUCCESS);
            detailsArea.setText(
                    "Customer    " + result.getCustomer().getName() + "\n"
                            + "Parcel        " + result.getParcel().getId() + "\n"
                            + "Fee             £" + String.format("%.2f", result.getFee()) + "\n\n"
                            + result.getMessage());
        } else {
            statusLabel.setText("NOT COMPLETED");
            statusLabel.setForeground(UiTheme.FAIL);
            statusLabel.setBackground(UiTheme.FAIL_BG);
            detailsArea.setBackground(UiTheme.FAIL_BG);
            detailsArea.setForeground(UiTheme.FAIL);
            detailsArea.setText(result.getMessage());
        }
        detailsArea.setCaretPosition(0);
    }
}
