
import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

public class GirlPortrait extends JPanel {

    public GirlPortrait() {
        setPreferredSize(new Dimension(600, 700));
        setBackground(new Color(235, 238, 230));
    }

    void oval(Graphics2D g, Color c,
              int x, int y, int w, int h) {
        g.setColor(c);
        g.fillOval(x, y, w, h);
    }

    void line(Graphics2D g, Color c,
              int x1, int y1, int x2, int y2, int width) {
        g.setColor(c);
        g.setStroke(new BasicStroke(width,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND));
        g.drawLine(x1, y1, x2, y2);
    }

    void plaid(Graphics2D g, Shape shape) {
        Shape old = g.getClip();
        g.clip(shape);

        g.setColor(new Color(205, 105, 110));
        g.fill(shape);

        g.setStroke(new BasicStroke(5));
        g.setColor(new Color(255, 225, 220));

        for (int x = 0; x < 600; x += 24)
            g.drawLine(x, 400, x, 700);

        for (int y = 400; y < 700; y += 24)
            g.drawLine(0, y, 600, y);

        g.setStroke(new BasicStroke(2));

        for (int x = 0; x < 600; x += 48)
            g.drawLine(x, 400, x, 700);

        for (int y = 400; y < 700; y += 48)
            g.drawLine(0, y, 600, y);

        g.setClip(old);
    }

    @Override
    protected void paintComponent(Graphics gr) {
        super.paintComponent(gr);

        Graphics2D g = (Graphics2D) gr.create();
        g.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Background
        g.setColor(new Color(225, 231, 218));
        g.fillRect(0, 0, 600, 700);

        // Background windows
        g.setColor(new Color(190, 210, 195));
        g.fillRect(20, 0, 120, 300);
        g.fillRect(440, 0, 140, 300);

        // Hair behind face
        oval(g, new Color(48, 38, 29),
             135, 25, 340, 380);

        // Ponytail
        oval(g, new Color(45, 34, 27),
             390, 15, 125, 230);

        // Neck
        g.setColor(new Color(224, 179, 151));
        g.fillRect(250, 380, 105, 130);

        // Face
        oval(g, new Color(238, 196, 169),
             155, 95, 300, 370);

        // Face shading
        oval(g, new Color(228, 173, 151),
             165, 240, 35, 115);
        oval(g, new Color(228, 173, 151),
             415, 240, 30, 115);

        // Hair top
        g.setColor(new Color(48, 37, 28));
        g.fillOval(145, 10, 315, 240);

        // Hairline
        g.setColor(new Color(48, 37, 28));
        g.fillOval(165, 35, 270, 155);

        // Hair side sections
        g.fillRoundRect(140, 130, 65, 300, 45, 45);
        g.fillRoundRect(400, 130, 65, 300, 45, 45);

        // Hair highlights
        line(g, new Color(85, 68, 51),
             205, 50, 180, 180, 3);
        line(g, new Color(85, 68, 51),
             250, 25, 225, 155, 3);
        line(g, new Color(85, 68, 51),
             380, 45, 420, 160, 3);

        // Eyebrows
        g.setColor(new Color(65, 45, 35));
        g.setStroke(new BasicStroke(8,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND));

        g.drawArc(185, 205, 100, 35, 10, 155);
        g.drawArc(325, 205, 100, 35, 10, 155);

        // Eyes
        oval(g, Color.WHITE, 190, 250, 85, 40);
        oval(g, Color.WHITE, 325, 250, 85, 40);

        // Iris
        oval(g, new Color(105, 105, 90),
             220, 251, 34, 35);
        oval(g, new Color(105, 105, 90),
             350, 251, 34, 35);

        // Pupils
        oval(g, Color.BLACK, 230, 258, 19, 23);
        oval(g, Color.BLACK, 360, 258, 19, 23);

        // Eye shine
        oval(g, Color.WHITE, 233, 260, 7, 7);
        oval(g, Color.WHITE, 363, 260, 7, 7);

        // Eyelashes
        line(g, Color.BLACK, 190, 260, 205, 250, 3);
        line(g, Color.BLACK, 405, 260, 390, 250, 3);

        // Nose
        g.setColor(new Color(175, 119, 103));
        g.setStroke(new BasicStroke(3));
        g.drawArc(275, 290, 45, 45, 250, 100);

        // Lips
        g.setColor(new Color(151, 79, 69));
        g.fillOval(255, 370, 95, 30);

        g.setColor(new Color(190, 110, 100));
        g.fillOval(265, 370, 75, 17);

        // Mouth line
        line(g, new Color(110, 58, 53),
             266, 385, 339, 385, 2);

        // Earrings
        oval(g, new Color(230, 195, 120),
             143, 330, 17, 17);
        oval(g, new Color(255, 255, 245),
             145, 350, 15, 20);

        oval(g, new Color(230, 195, 120),
             445, 330, 17, 17);
        oval(g, new Color(255, 255, 245),
             446, 350, 15, 20);

        // Shirt
        Path2D shirt = new Path2D.Double();
        shirt.moveTo(250, 465);
        shirt.lineTo(190, 480);
        shirt.lineTo(75, 700);
        shirt.lineTo(530, 700);
        shirt.lineTo(420, 480);
        shirt.lineTo(350, 465);
        shirt.closePath();

        plaid(g, shirt);

        // White inner shirt
        g.setColor(new Color(250, 248, 245));
        Polygon inner = new Polygon(
            new int[]{250, 350, 390, 210},
            new int[]{465, 465, 700, 700}, 4);
        g.fillPolygon(inner);

        // Shirt collar
        g.setColor(new Color(255, 250, 245));
        Polygon collar1 = new Polygon(
            new int[]{245, 285, 300, 220},
            new int[]{465, 490, 550, 510}, 4);
        g.fillPolygon(collar1);

        Polygon collar2 = new Polygon(
            new int[]{350, 310, 300, 400},
            new int[]{465, 490, 550, 510}, 4);
        g.fillPolygon(collar2);

        g.setColor(new Color(215, 180, 170));
        g.drawPolygon(collar1);
        g.drawPolygon(collar2);

        g.dispose();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Girl Portrait");

        frame.setDefaultCloseOperation(
            JFrame.EXIT_ON_CLOSE);

        frame.add(new GirlPortrait());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
