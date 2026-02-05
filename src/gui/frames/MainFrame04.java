package gui.frames;

import gui.components.MenuBar;
import java.awt.*;
import javax.swing.*;


public class MainFrame04 extends JFrame {

    private JDesktopPane desktopPane;

    public MainFrame04() {
        initUI();
    }

    private void initUI() {
        setTitle("SubMenuItem Demo");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        desktopPane = new JDesktopPane();
        desktopPane.setBackground(new Color(0,0,0));
        setContentPane(desktopPane);

        setJMenuBar(new MenuBar(desktopPane));

        setVisible(true);
    }

}
