package View;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MenuView extends JFrame {

    public JButton btnKendaraan;
    public JButton btnSopir;
    public JButton btnLogout;

    public MenuView(String username) {

        setTitle("Menu");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        panel.setLayout(new GridLayout(4, 1, 10, 10));

        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel label = new JLabel("Selamat Datang, " + username + "!");
        label.setHorizontalAlignment(SwingConstants.CENTER);

        panel.add(label);

        btnKendaraan = new JButton("Data Kendaraan");
        btnSopir = new JButton("Data Sopir");
        btnLogout = new JButton("Logout");

        panel.add(btnKendaraan);
        panel.add(btnSopir);
        panel.add(btnLogout);

        add(panel);

        btnKendaraan.addActionListener(e -> {
            dispose();
            new KendaraanView();
        });

        btnSopir.addActionListener(e -> {
            dispose();
            new SopirView();
        });

        btnLogout.addActionListener(e -> {
            dispose();
            new LoginView();
        });

        setVisible(true);
    }
}