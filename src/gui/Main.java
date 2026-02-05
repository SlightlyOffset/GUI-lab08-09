/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gui;

import gui.frames.MainFrame03;
import javax.swing.SwingUtilities;

/**
 *
 * @author White
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame03 frame = new MainFrame03();
            frame.setVisible(true);
        });
    }

}
