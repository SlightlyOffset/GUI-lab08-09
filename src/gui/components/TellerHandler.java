package gui.components;
import java.awt.event.*;
import javax.swing.*;

public class TellerHandler implements ActionListener {

    private final TellerInfoPanel infoPanel;

    public TellerHandler(TellerInfoPanel infoPanel) {
        this.infoPanel = infoPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        switch (command) {
            case "Deposit":
                deposit();
                break;
            case "Withdraw":
                withdraw();
                break;
            case "Exit":
                System.exit(0);
            default:
                break;
        }

    }

    private void deposit() {
        String amount = infoPanel.getAmount();
        String balance = infoPanel.getBalance();

        if (!amount.isEmpty()) {
            double newBalance = Double.parseDouble(balance) + Double.parseDouble(amount);
            infoPanel.setBalance(String.valueOf(newBalance));
            infoPanel.setAmount("0.0");
        }
        else {
            JOptionPane.showMessageDialog(null, "Please enter an amount to deposit");
        }
    }

    private void withdraw() {
        String amount = infoPanel.getAmount();
        String balance = infoPanel.getBalance();


        if (!amount.isEmpty() && Double.parseDouble(amount) <= Double.parseDouble(balance)) {
            Double newBalance = Double.parseDouble(balance) - Double.parseDouble(amount);
            infoPanel.setBalance(String.valueOf(newBalance));
            infoPanel.setAmount("0.0");
        }
        else if (amount.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter an amount to withdraw");
        }
        else {
            JOptionPane.showMessageDialog(null, "Insufficient funds");
        }
    }


}