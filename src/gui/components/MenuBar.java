package gui.components;

import java.awt.event.*;
import javax.swing.*;

public class MenuBar extends JMenuBar {
    private JMenu _file;
    private JMenu _edit;
    private JMenu _view;
    private JMenu _new;
    private JMenuItem _open;
    private JMenuItem _save;
    private JMenuItem _exit;
    private JMenuItem _window;
    private JMenuItem _message;
    private int windowCount = 1;

    public MenuBar(JDesktopPane desktopPane) {
        initComponents(desktopPane);
    }

    @SuppressWarnings("Convert2Lambda")
    private void initComponents(JDesktopPane desktopPane) {
        _file = new JMenu("File");
        _edit = new JMenu("Edit");
        _view = new JMenu("View");
        _new = new JMenu("New");
        _open = new JMenuItem("Open");
        _save = new JMenuItem("Save");
        _exit = new JMenuItem("Exit");
        _window = new JMenuItem("Window");
        _message = new JMenuItem("Message");

        _file.add(_new); _new.add(_window); _new.add(_message);
        _file.add(_open);
        _file.add(_save);
        _file.add(_exit);

        add(_file);
        add(_edit);
        add(_view);

        _window.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JInternalFrame frame = new JInternalFrame("Internal Window " + windowCount++, true, true, true, true);
                frame.setSize(300, 200);
                frame.setVisible(true);
                int offset = desktopPane.getAllFrames().length * 20;
                frame.setLocation(offset, offset);
                desktopPane.add(frame);
            }
        });

    }
}
