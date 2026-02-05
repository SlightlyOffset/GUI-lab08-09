package gui.frames;

import gui.components.ActionHandler;
import gui.components.CalButtons;
import gui.components.TextField;
import java.awt.*;
import javax.swing.*;

public class MainFrame02 extends JFrame {

    private TextField display;

    public MainFrame02() {
        initUI();
    }

    private void initUI() {
        setTitle("My Calculator");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        display = new TextField();
        add(display, BorderLayout.NORTH);

        add(new CalButtons(new ActionHandler(display)), BorderLayout.CENTER);

        setVisible(true);
    }
}

