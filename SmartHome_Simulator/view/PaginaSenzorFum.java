package view;

import control.SmartHomeControl;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PaginaSenzorFum extends JPanel {
    private MainFrame frame;
    private SmartHomeControl controller;
    private JLabel imagineSenzor;
    private JLabel statusFum;
    private JLabel statusBec;
    private JButton btnBack;

    public PaginaSenzorFum(MainFrame frame, SmartHomeControl controller) {
        this.frame = frame;
        this.controller = controller;

        controller.pornesteSenzorFum();

        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(43, 43, 43));
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Titlu
        JLabel labelTitlu = new JLabel(" Senzor de Fum", SwingConstants.CENTER);
        labelTitlu.setForeground(new Color(255, 255, 255));
        labelTitlu.setFont(new Font("Segoe UI", Font.BOLD, 28));
        add(labelTitlu, BorderLayout.NORTH);

        // Imagine Senzor
        imagineSenzor = new JLabel(new ImageIcon("view/senzor_fum.png"));
        imagineSenzor.setHorizontalAlignment(SwingConstants.CENTER);
        add(imagineSenzor, BorderLayout.CENTER);

        // Statusuri
        JPanel statusPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        statusPanel.setBackground(new Color(43, 43, 43));

        statusFum = new JLabel("Fum detectat: NU", SwingConstants.CENTER);
        statusFum.setFont(new Font("Segoe UI", Font.BOLD, 20));
        statusFum.setForeground(Color.WHITE);

        statusBec = new JLabel("Alarma este oprită!", SwingConstants.CENTER);
        statusBec.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        statusBec.setForeground(new Color(200, 200, 200));

        statusPanel.add(statusFum);
        statusPanel.add(statusBec);
        add(statusPanel, BorderLayout.EAST);

        // Buton Simulare
        JButton btnDetectare = new JButton("Simulează Fum");
        MainFrame.stilizeazaButon(btnDetectare);
        btnDetectare.addActionListener(e -> {
            controller.detecteazaFumul();
            boolean alerta = controller.alertaFum();
            statusFum.setText("Fum detectat: " + (alerta ? "DA" : "NU"));
            statusBec.setText("Alarma este " + (alerta ? "pornita!" : "oprita!"));
            statusFum.setForeground(alerta ? new Color(255, 87, 34) : Color.WHITE);
        });

        // Buton Înapoi
        btnBack = new JButton("Înapoi la Meniu");
        MainFrame.stilizeazaButon(btnBack);
        btnBack.addActionListener(e -> frame.schimbaPagina("MENIU"));

        JPanel panouSud = new JPanel();
        panouSud.setBackground(new Color(43, 43, 43));
        panouSud.add(btnDetectare);
        panouSud.add(btnBack);

        add(panouSud, BorderLayout.SOUTH);
    }
}
