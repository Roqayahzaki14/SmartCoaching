/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smartcoaching.logic;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JButton;
import javax.swing.JComponent;

/**
 *
 * @author roqayahzaki
 */
public class RoundedButtons {

    
    
    public RoundedButtons(JButton button, Color color) {

        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);

        button.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(color);
                g2.fillRoundRect(
                        0, 0, c.getWidth(), c.getHeight(), 25, 25
                );

                g2.setFont(c.getFont());
                g2.setColor(c.getForeground());

                FontMetrics fm = g2.getFontMetrics();
                String text = button.getText();

                int x = (c.getWidth() - fm.stringWidth(text)) / 2;
                int y = (c.getHeight() - fm.getHeight()) / 2
                        + fm.getAscent();

                g2.drawString(text, x, y);
                g2.dispose();
            }
        });
    }
}
