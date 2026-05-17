package View;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import Controller.KendaraanController;

public class KendaraanFormView extends JFrame {

    public String mode;
    public int id;

    public JTextField tfPlat;
    public JTextField tfJenis;
    public JTextField tfMerk;

    public JButton btnSimpan;
    public JButton btnBatal;

    public KendaraanFormView(JFrame parent, String mode) {

        this.mode = mode;
        setTitle(mode + " Kendaraan");
        setSize(400, 300);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        mainPanel.setBorder(
                new EmptyBorder(20, 20, 20, 20)
        );
        JLabel title = new JLabel(mode + " Kendaraan");

        title.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel formPanel = new JPanel(
                new GridLayout(3, 2, 10, 10)
        );

        formPanel.add(new JLabel("Plat Nomor"));
        tfPlat = new JTextField();
        formPanel.add(tfPlat);

        formPanel.add(new JLabel("Jenis"));
        tfJenis = new JTextField();
        formPanel.add(tfJenis);

        formPanel.add(new JLabel("Merk"));
        tfMerk = new JTextField();
        formPanel.add(tfMerk);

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
            new KendaraanView();
        });

        new KendaraanController(this);

        setVisible(true);

    }

    public KendaraanFormView(
            JFrame parent,
            String mode,
            int id,
            String plat,
            String jenis,
            String merk
    ) {
        this(parent, mode);
        this.id = id;
        
        tfPlat.setText(plat);
        tfJenis.setText(jenis);
        tfMerk.setText(merk);
    }
}
