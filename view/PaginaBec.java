package view;

import control.SmartHomeControl;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.HttpURLConnection;
import java.net.URL;

public class PaginaBec extends JPanel {
    private MainFrame frame;
    private SmartHomeControl controller;
    private JLabel imagineBec;
    private JButton btnBack;

    public PaginaBec(MainFrame frame, SmartHomeControl controller) {
        this.frame = frame;
        this.controller = controller;

        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(43, 43, 43));
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Titlu
        JLabel labelTitlu = new JLabel("Control Bec", SwingConstants.CENTER);
        labelTitlu.setForeground(Color.WHITE);
        labelTitlu.setFont(new Font("Segoe UI", Font.BOLD, 28));
        add(labelTitlu, BorderLayout.NORTH);

        // Imagine Bec
        imagineBec = new JLabel();
        imagineBec.setHorizontalAlignment(SwingConstants.CENTER);
        imagineBec.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        imagineBec.setIcon(new ImageIcon("view/bec_stins.png"));

        imagineBec.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                boolean aprins = controller.esteBec1Activ();

                if (aprins) {
                    controller.opresteBec1();
                    imagineBec.setIcon(new ImageIcon("view/bec_stins.png"));
                    trimiteComandaWiFi("off");
                } else {
                    controller.pornesteBec1();
                    imagineBec.setIcon(new ImageIcon("view/bec_aprins.png"));
                    trimiteComandaWiFi("on");
                }
            }
        });

        add(imagineBec, BorderLayout.CENTER);

        // Buton Înapoi
        btnBack = new JButton("Înapoi la Meniu");
        MainFrame.stilizeazaButon(btnBack);
        btnBack.addActionListener(e -> frame.schimbaPagina("MENIU"));

        JPanel panouSud = new JPanel();
        panouSud.setBackground(new Color(43, 43, 43));
        panouSud.add(btnBack);

        add(panouSud, BorderLayout.SOUTH);
    }

    private void trimiteComandaWiFi(String stare) {
        try {
            String ipEsp32 = "http://192.168.100.41"; 
            String url = ipEsp32 + "/led?state=" + stare;
            HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(2000);
            conn.setReadTimeout(2000);
            conn.getResponseCode();
            conn.disconnect();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
