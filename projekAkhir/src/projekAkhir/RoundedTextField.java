/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projekAkhir;

/**
 *
 * @author DELL
 */
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
public class RoundedTextField extends JTextField {

    private int radius = 20;

    // Constructor tanpa parameter untuk NetBeans Palette
    public RoundedTextField() {
        super();

        setOpaque(false);
        setBackground(Color.WHITE);
        setForeground(Color.BLACK);
        setCaretColor(Color.BLACK);
        setBorder(new EmptyBorder(8, 12, 8, 12));
        setFont(new Font("Arial", Font.PLAIN, 14));
    }

    // Mengatur kelengkungan sudut
    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Menggambar background melengkung
        g2.setColor(getBackground());

        g2.fill(new RoundRectangle2D.Float(
            0, 0,
            getWidth() - 1,
            getHeight() - 1,
            radius, radius
        ));

        g2.dispose();

        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Warna garis berubah ketika kolom dipilih
        if (hasFocus()) {
            g2.setColor(new Color(41, 128, 185));
        } else {
            g2.setColor(new Color(200, 200, 200));
        }

        g2.draw(new RoundRectangle2D.Float(
            0, 0,
            getWidth() - 1,
            getHeight() - 1,
            radius, radius
        ));

        g2.dispose();
    }
}
