package view;

import control.SmartHomeControl;
import javax.swing.*;
import java.awt.*;

public class PaginaTermostat extends JPanel {
    private MainFrame frame;
    private SmartHomeControl controller;
    private JLabel imagineTermostat;
    private JLabel temperatura;
    private JSlider slider;
    private JButton btnBack;

    public PaginaTermostat(MainFrame frame, SmartHomeControl controller) {
        this.frame = frame;
        this.controller = controller;

        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(43, 43, 43));
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

       
        JLabel labelTitlu = new JLabel("Control Termostat", SwingConstants.CENTER);
        labelTitlu.setForeground(Color.WHITE);
        labelTitlu.setFont(new Font("Segoe UI", Font.BOLD, 28));
        add(labelTitlu, BorderLayout.NORTH);

        
        JPanel panouCentral = new JPanel(new GridBagLayout());
        panouCentral.setBackground(new Color(43, 43, 43));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        
        imagineTermostat = new JLabel(new ImageIcon("view/termostat.png"));
        imagineTermostat.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panouCentral.add(imagineTermostat, gbc);

        
        temperatura = new JLabel("Temperatura: 20°C", SwingConstants.CENTER);
        temperatura.setFont(new Font("Segoe UI", Font.BOLD, 20));
        temperatura.setForeground(Color.WHITE);
        gbc.gridy = 1;
        panouCentral.add(temperatura, gbc);

        
        slider = new JSlider(JSlider.HORIZONTAL, 15, 30, 20);
        slider.setBackground(new Color(43, 43, 43));
        slider.setForeground(Color.WHITE);
        slider.setMajorTickSpacing(5);
        slider.setMinorTickSpacing(1);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        slider.setPreferredSize(new Dimension(600, 60));
        gbc.gridy = 2;
        panouCentral.add(slider, gbc);

        slider.addChangeListener(e -> {
            int temp = slider.getValue();
            controller.seteazaTemperatura(temp);
            temperatura.setText("Temperatura: " + temp + "°C");
        });

        add(panouCentral, BorderLayout.CENTER);

        
        btnBack = new JButton(" Înapoi la Meniu");
        MainFrame.stilizeazaButon(btnBack);
        btnBack.addActionListener(e -> frame.schimbaPagina("MENIU"));

        JPanel panouSud = new JPanel();
        panouSud.setBackground(new Color(43, 43, 43));
        panouSud.add(btnBack);
        add(panouSud, BorderLayout.SOUTH);
    }
}
