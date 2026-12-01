
import javax.swing.*;
import java.awt.*;

public class BTSLogo extends JPanel {

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Background
        setBackground(Color.WHITE);

        // Left BTS door
        Polygon left = new Polygon(
            new int[]{380, 497, 497, 380},
            new int[]{25, 120, 410, 453},
            4
        );

        // Right BTS door
        Polygon right = new Polygon(
            new int[]{644, 527, 527, 644},
            new int[]{25, 120, 410, 453},
            4
        );

        // Gradient for left door
        GradientPaint gp1 = new GradientPaint(
            400, 25, new Color(170, 185, 240),
            450, 453, new Color(255, 145, 190)
        );

        // Gradient for right door
        GradientPaint gp2 = new GradientPaint(
            550, 25, new Color(145, 195, 245),
            600, 453, new Color(255, 150, 190)
        );

        g2.setPaint(gp1);
        g2.fillPolygon(left);

        g2.setPaint(gp2);
        g2.fillPolygon(right);

        // BTS letters
        Font font = new Font("SansSerif", Font.BOLD, 115);

        g2.setFont(font);

        // B
        g2.setPaint(new GradientPaint(
            380, 480, new Color(255, 190, 110),
            430, 575, new Color(240, 160, 90)
        ));
        g2.drawString("B", 375, 575);

        // T
        g2.setPaint(new GradientPaint(
            480, 480, new Color(255, 150, 160),
            540, 575, new Color(255, 180, 145)
        ));
        g2.drawString("T", 480, 575);

        // S
        g2.setPaint(new GradientPaint(
            590, 480, new Color(255, 145, 190),
            650, 575, new Color(240, 130, 180)
        ));
        g2.drawString("S", 595, 575);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("BTS ARMY 💜");

        BTSLogo logo = new BTSLogo();

        frame.add(logo);
        frame.setSize(1024, 620);
        frame.setDefaultCloseOperation(
            JFrame.EXIT_ON_CLOSE
        );
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
