package gui.components;
import java.awt.event.ActionListener;
import javax.swing.*;

public class TellerButtonsPanel extends JPanel {
    private JButton depositBtn;
    private JButton withdrawBtn;
    private JButton exitBtn;

    public TellerButtonsPanel(ActionListener listener) {
        initComponents(listener);
    }

    private void initComponents(ActionListener listener) {
        depositBtn = new JButton("Deposit");
        withdrawBtn = new JButton("Withdraw");
        exitBtn = new JButton("Exit");

        depositBtn.addActionListener(listener);
        withdrawBtn.addActionListener(listener);
        exitBtn.addActionListener(listener);

        add(depositBtn);
        add(withdrawBtn);
        add(exitBtn);
    }

}
