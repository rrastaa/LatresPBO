package View;

import Controller.SopirController;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SopirFormView extends JFrame {

    public String mode;
    public int id;

    public JTextField tfNama;
    public JTextField tfSim;
    public JTextField tfHp;

    public JButton btnSimpan;
    public JButton btnBatal;

    public SopirFormView(JFrame parent, String mode) {

        this.mode = mode;

        setTitle(mode + " Sopir");
        setSize(400, 300);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        mainPanel.setBorder(
                new EmptyBorder(20, 20, 20, 20)
        );

        JLabel title = new JLabel(mode + " Sopir");

        title.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel formPanel = new JPanel(
                new GridLayout(3, 2, 10, 10)
        );

        formPanel.add(new JLabel("Nama"));
        tfNama = new JTextField();
        formPanel.add(tfNama);

        formPanel.add(new JLabel("No SIM"));
        tfSim = new JTextField();
        formPanel.add(tfSim);

        formPanel.add(new JLabel("No HP"));
        tfHp = new JTextField();
        formPanel.add(tfHp);

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 10)
        );

        btnSimpan = new JButton("Simpan");
        btnBatal = new JButton("Batal");

        buttonPanel.add(btnSimpan);
        buttonPanel.add(btnBatal);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        btnBatal.addActionListener(e -> {
            dispose();
            new SopirView();
        });

        new SopirController(this);

        setVisible(true);
    }

    public SopirFormView(
            JFrame parent,
            String mode,
            int id,
            String nama,
            String sim,
            String hp
    ) {
        this(parent, mode);
        this.id = id;

        tfNama.setText(nama);
        tfSim.setText(sim);
        tfHp.setText(hp);
    }
}