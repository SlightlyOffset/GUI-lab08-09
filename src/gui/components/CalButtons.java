package gui.components;
import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;

public class CalButtons extends JPanel {
    public CalButtons(ActionListener listener) {
        initComponents(listener);
    }

    private void initComponents(ActionListener listener) {
        setLayout(new GridLayout(4, 4, 2, 2));

        String[] labels = {
            "7", "8", "9", "+",
            "4", "5", "6", "-",
            "1", "2", "3", "x",
            "0", "C", "=", "/"
        };

        for (String label : labels) {
            JButton btn = new JButton(label);
            btn.addActionListener(listener);
            add(btn);
        }
    }

}
