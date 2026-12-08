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
import javax.swing.JButton;
public class RoundedButton extends JButton {

    private int radius = 20;

    // Constructor tanpa parameter untuk NetBeans Palette
    public RoundedButton() {
        this("");
    }

    public RoundedButton(String text) {
        super(text);

        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setBackground(new Color(41, 128, 185));
        setForeground(Color.WHITE);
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

        g2.setColor(getBackground());

        g2.fill(new RoundRectangle2D.Float(
            0, 0,
            getWidth(), getHeight(),
            radius, radius
        ));

        g2.dispose();

        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {
        // Menghilangkan border bawaan
    }}