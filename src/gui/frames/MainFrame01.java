package gui.frames;

import gui.components.TextField;
import java.awt.*;
import javax.swing.*;

public class MainFrame01 extends JFrame {

    public MainFrame01() {
        initUI();
    }

    private void initUI() {
        setTitle("Calculator");
        setSize(400, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        setLayout(new GridLayout(4, 1));

        add(new TextField());
        add(new TextField());

        addButtons();

        add(new TextField());

        setVisible(true);
    }

    private void addButtons() {
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(new Button("Add"));
        buttonPanel.add(new Button("Substract"));
        buttonPanel.add(new Button("Multiply"));
        buttonPanel.add(new Button("Divide"));

        add(buttonPanel);
    }

}
