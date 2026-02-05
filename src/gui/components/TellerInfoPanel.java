package gui.components;
import java.awt.*;
import javax.swing.*;


public class TellerInfoPanel extends JPanel{
    private JTextField balanceField;
    private JTextField amountField;
    private JLabel balanceLabel;
    private JLabel amountLabel;

    public TellerInfoPanel() {
        initComponents();
    }

    private void initComponents() {
        setLayout(new GridLayout(2, 2));

        balanceLabel = new JLabel();
        balanceField = new JTextField();
        amountLabel = new JLabel();
        amountField = new JTextField();

        balanceLabel.setText("Balance");
        balanceField.setText("6000.0");
        balanceField.setEditable(false);

        amountLabel.setText("Amount");
        amountField.setText("0.0");
        amountField.setEditable(true);

        add(balanceLabel);
        add(balanceField);
        add(amountLabel);
        add(amountField);

        setVisible(true);
    }

    public String getBalance() {
        if (balanceField.getText().isEmpty()) return "0.0";
        return balanceField.getText();
    }
    public void setBalance(String balance) {
        balanceField.setText(balance);
    }

    public String getAmount() {
        return amountField.getText();
    }
    public void setAmount(String amount) {
        amountField.setText(amount);
    }



}
