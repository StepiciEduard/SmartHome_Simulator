package view;

import control.SmartHomeControl;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PaginaUsa extends JPanel {
    private MainFrame frame;
    private SmartHomeControl controller;
    private JLabel imagineUsa;
    private JLabel statusUsa;
    private JButton btnDeschide;
    private JButton btnInchide;
    private JButton btnBack;

    public PaginaUsa(MainFrame frame, SmartHomeControl controller) {
        this.frame = frame;
        this.controller = controller;

        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(43, 43, 43));
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Titlu
        JLabel labelTitlu = new JLabel("Control Ușă", SwingConstants.CENTER);
        labelTitlu.setForeground(new Color(255, 255, 255));
        labelTitlu.setFont(new Font("Segoe UI", Font.BOLD, 28));
        add(labelTitlu, BorderLayout.NORTH);

        // Imagine Ușă
        imagineUsa = new JLabel(new ImageIcon("view/usa.png"));
        imagineUsa.setHorizontalAlignment(SwingConstants.CENTER);
        add(imagineUsa, BorderLayout.CENTER);

        // Status Ușă
        statusUsa = new JLabel("Ușa este închisă", SwingConstants.CENTER);
        statusUsa.setFont(new Font("Segoe UI", Font.BOLD, 20));
        statusUsa.setForeground(Color.WHITE);
        add(statusUsa, BorderLayout.EAST);

        // Butoane Control
        JPanel panouButoane = new JPanel(new GridLayout(2, 1, 10, 10));
        panouButoane.setBackground(new Color(43, 43, 43));

        btnDeschide = new JButton("Deschide Ușa");
        btnInchide = new JButton("Închide Ușa");
        MainFrame.stilizeazaButon(btnDeschide);
        MainFrame.stilizeazaButon(btnInchide);

        btnDeschide.addActionListener(e -> {
            controller.deschideUsa();
            actualizeazaStatus();
        });

        btnInchide.addActionListener(e -> {
            controller.inchideUsa();
            actualizeazaStatus();
        });

        panouButoane.add(btnDeschide);
        panouButoane.add(btnInchide);

        // Buton Înapoi
        btnBack = new JButton("Înapoi la Meniu");
        MainFrame.stilizeazaButon(btnBack);
        btnBack.addActionListener(e -> frame.schimbaPagina("MENIU"));

        JPanel panouSud = new JPanel();
        panouSud.setBackground(new Color(43, 43, 43));
        panouSud.add(panouButoane);
        panouSud.add(btnBack);

        add(panouSud, BorderLayout.SOUTH);
    }

    private void actualizeazaStatus() {
        if (controller.esteUsaDeschisa()) {
            statusUsa.setText("Ușa este deschisa");
        } else {
            statusUsa.setText("Ușa este închisa");
        }
    }
}
