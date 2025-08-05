package view;

import control.SmartHomeControl;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.geom.RoundRectangle2D;

public class PanouMeniu extends JPanel {
    private MainFrame frame;
    private Timer animationTimer;
    private float alpha = 0.0f;
    private boolean fadeIn = true;

    public PanouMeniu(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(33, 33, 33));  // Fundal mai închis
        setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        // Titlu cu efect de fade
        JLabel titlu = new JLabel("Smart Home Simulator", SwingConstants.CENTER);
        titlu.setFont(new Font("Segoe UI", Font.BOLD, 42));  // Font mai mare
        titlu.setForeground(new Color(255, 255, 255));
        titlu.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0));  // Mai mult spațiu sub titlu
        add(titlu, BorderLayout.NORTH);

        // Panou de butoane cu efect de gradient
        JPanel panelButon = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();
                Color color1 = new Color(33, 33, 33);
                Color color2 = new Color(45, 45, 45);
                GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        panelButon.setLayout(new GridLayout(2, 2, 40, 40));  // Mai mult spațiu între butoane
        panelButon.setOpaque(false);

        // Butoane cu stil personalizat și efecte
        JButton btnBec = createButton(" Control Bec", "BEC", new Color(255, 193, 7));
        JButton btnUsa = createButton(" Control Ușă", "USA", new Color(33, 150, 243));
        JButton btnTermostat = createButton(" Control Termostat", "TERMOSTAT", new Color(76, 175, 80));
        JButton btnSenzorFum = createButton(" Senzor de Fum", "SENZOR", new Color(244, 67, 54));
        
        // Adăugare efecte hover și click pentru butoane
        addButtonEffects(btnBec);
        addButtonEffects(btnUsa);
        addButtonEffects(btnTermostat);
        addButtonEffects(btnSenzorFum);
        
        panelButon.add(btnBec);
        panelButon.add(btnUsa);
        panelButon.add(btnTermostat);
        panelButon.add(btnSenzorFum);

        JPanel centru = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gp = new GradientPaint(0, 0, new Color(40, 40, 40), 
                    getWidth(), getHeight(), new Color(50, 50, 50));
                g2d.setPaint(gp);
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 30, 30));
                
                g2d.setColor(new Color(0, 0, 0, 30));
                g2d.fill(new RoundRectangle2D.Float(2, 2, getWidth()-4, getHeight()-4, 30, 30));
            }
        };
        centru.setOpaque(false);
        centru.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        centru.add(panelButon, BorderLayout.CENTER);
        add(centru, BorderLayout.CENTER);
    }


    private JButton createButton(String text, String pagina, Color color) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Gradient pentru buton
                GradientPaint gp = new GradientPaint(0, 0, getBackground(), 
                    0, getHeight(), getBackground().darker());
                g2d.setPaint(gp);
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 25, 25));
                
                // Umbră subtilă
                g2d.setColor(new Color(0, 0, 0, 30));
                g2d.fill(new RoundRectangle2D.Float(2, 2, getWidth()-4, getHeight()-4, 25, 25));
                
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 22));  // Font mai mare
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));  // Butoane mai mari
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> frame.schimbaPagina(pagina));
        return btn;
    }

    private void addButtonEffects(JButton button) {
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Color originalColor = button.getBackground();
                button.setBackground(originalColor.brighter());
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(originalColor.brighter(), 3),
                    BorderFactory.createEmptyBorder(22, 32, 22, 32)
                ));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                Color originalColor = button.getBackground();
                button.setBackground(originalColor.darker());
                button.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));
            }

            public void mousePressed(java.awt.event.MouseEvent evt) {
                button.setLocation(button.getX() + 3, button.getY() + 3);
            }

            public void mouseReleased(java.awt.event.MouseEvent evt) {
                button.setLocation(button.getX() - 3, button.getY() - 3);
            }
        });
    }
}
