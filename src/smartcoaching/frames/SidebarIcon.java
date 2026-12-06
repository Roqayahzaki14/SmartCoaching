package smartcoaching.frames;

import javax.swing.Icon;
import java.awt.*;

public class SidebarIcon implements Icon {

    private final String type;

    public SidebarIcon(String type) {
        this.type = type;
    }

    @Override
    public int getIconWidth() {
        return 20;
    }

    @Override
    public int getIconHeight() {
        return 20;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.translate(x, y);

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(Color.WHITE);

        g2.setStroke(new BasicStroke(
                1.6f,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND));

        switch (type) {
            case "edit":
                g2.setColor(Color.WHITE);
                g2.drawPolygon(
                        new int[]{3, 5, 14, 17, 8},
                        new int[]{17, 11, 2, 5, 14},
                        5);
                g2.drawLine(12, 4, 15, 7);
                break;

            case "lock":
                g2.setColor(new Color(57, 69, 46));
                g2.drawRoundRect(4, 8, 12, 10, 3, 3);
                g2.drawArc(6, 2, 8, 12, 0, 180);
                g2.fillOval(9, 11, 2, 3);
                g2.drawLine(10, 13, 10, 15);
                break;
            case "account":
                g2.drawOval(7, 2, 6, 6);
                g2.drawRoundRect(3, 11, 14, 7, 5, 5);
                break;

            case "search":
                g2.drawOval(2, 2, 11, 11);
                g2.drawLine(12, 12, 18, 18);
                break;

            case "purchases":
                g2.drawRoundRect(3, 6, 14, 12, 2, 2);
                g2.drawArc(7, 1, 6, 10, 0, 180);
                break;

            case "logout":
                g2.drawRoundRect(2, 2, 9, 16, 2, 2);
                g2.drawLine(8, 10, 18, 10);
                g2.drawLine(14, 6, 18, 10);
                g2.drawLine(14, 14, 18, 10);
                break;
        }

        g2.dispose();
    }
}
