package gui.frames;

import gui.components.TellerButtonsPanel;
import gui.components.TellerHandler;
import gui.components.TellerInfoPanel;
import javax.swing.*;

public class MainFrame03 extends JFrame {

    private TellerInfoPanel infoPanel;

    public MainFrame03() {
        initUI();
    }

    private void initUI() {
        setTitle("Teller GUI");
        setSize(250, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        infoPanel = new TellerInfoPanel();
        add(infoPanel);
        add(new TellerButtonsPanel(new TellerHandler(infoPanel)));

        setVisible(true);

    }
}