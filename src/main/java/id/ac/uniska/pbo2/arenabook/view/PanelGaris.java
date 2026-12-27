/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.view;

import java.awt.*;
import javax.swing.JPanel;

public class PanelGaris extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int w = getWidth(), h = getHeight();
        g.setColor(new Color(255, 255, 255, 200));
        g.drawRect(20, 20, w - 40, h - 40);
        g.drawLine(20, h / 2, w - 20, h / 2);
        g.drawOval(w / 2 - 80, h / 2 - 80, 160, 160);
    }
}