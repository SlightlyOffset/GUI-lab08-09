package gui.components;
import java.awt.*;
import javax.swing.*;

public class TextField extends JPanel {
    private JTextField textField;

    public TextField() {
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());
        textField = new JTextField(50);
        add(textField, BorderLayout.CENTER);
    }

    public void setText(String text) {
        textField.setText(text);
    }

    public String getText() {
        return textField.getText();
    }
}
