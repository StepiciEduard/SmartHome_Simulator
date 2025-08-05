package view;

import control.SmartHomeControl;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel cardPanel;
    private SmartHomeControl controller;

    public MainFrame() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            System.err.println("Failed to initialize look and feel");
        }

        controller = new SmartHomeControl();
        setTitle("Smart Home Simulator");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setUIFont(new Font("Segoe UI", Font.PLAIN, 14));
        getContentPane().setBackground(new Color(43, 43, 43));

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.setBackground(new Color(43, 43, 43));

        cardPanel.add(new PanouMeniu(this), "MENIU");
        cardPanel.add(new PaginaBec(this, controller), "BEC");
        cardPanel.add(new PaginaUsa(this, controller), "USA");
        cardPanel.add(new PaginaTermostat(this, controller), "TERMOSTAT");
        cardPanel.add(new PaginaSenzorFum(this, controller), "SENZOR");

        add(cardPanel);

        startServer();
    }

    public void schimbaPagina(String numePagina) {
        cardLayout.show(cardPanel, numePagina);
    }

    private void startServer() {
        new Thread(() -> {
            try (ServerSocket serverSocket = new ServerSocket(5050)) {
                System.out.println("Aplicatia este conectata la Wi-Fi");
                while (true) {
                    Socket client = serverSocket.accept();
                    try (OutputStream out = client.getOutputStream()) {
                        String status = getSmartHomeStatus();
                        out.write(status.getBytes());
                        out.flush();
                    }
                    client.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private String getSmartHomeStatus() {
        return "Stare SmartHome:\n" +
               "Bec aprins: " + controller.esteBec1Activ() + "\n" +
               "Temperatura: " + controller.getTemperatura() + "°C\n" +
               "Usa deschisa: " + controller.esteUsaDeschisa() + "\n" +
               "Fum detectat: " + controller.alertaFum();
    }

    public static void stilizeazaButon(JButton b) {
        b.setFont(new Font("Segoe UI", Font.BOLD, 16));
        b.setBackground(new Color(255, 87, 34));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setContentAreaFilled(true);
        b.setOpaque(true);
        b.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private static void setUIFont(Font f) {
        UIManager.put("Label.font", f);
        UIManager.put("Button.font", f);
        UIManager.put("TextField.font", f);
        UIManager.put("TextArea.font", f);
        UIManager.put("ComboBox.font", f);
        UIManager.put("List.font", f);
        UIManager.put("Table.font", f);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
