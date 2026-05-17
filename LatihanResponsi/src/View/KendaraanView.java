package View;

import Controller.KendaraanController;
import View.KendaraanFormView;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class KendaraanView extends JFrame {

    public JTextField tfSearch;

    public JButton btnTambah;
    public JButton btnEdit;
    public JButton btnHapus;
    public JButton btnCari;
    public JButton btnKembali;

    public JTable table;

    public KendaraanView() {

        setTitle("Data Kendaraan");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel headerPanel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Tabel Data Kendaraan");
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        tfSearch = new JTextField(15);
        btnCari = new JButton("Cari");

        searchPanel.add(tfSearch);
        searchPanel.add(btnCari);

        headerPanel.add(title, BorderLayout.WEST);
        headerPanel.add(searchPanel, BorderLayout.EAST);

        table = new JTable();

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBorder(
                new LineBorder(Color.BLACK, 2)
        );

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        btnTambah = new JButton("Tambah");
        btnEdit = new JButton("Edit");
        btnHapus = new JButton("Hapus");
        btnKembali = new JButton("Kembali");

        buttonPanel.add(btnTambah);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnHapus);
        buttonPanel.add(btnKembali);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        btnTambah.addActionListener(e -> {
            dispose();
            new KendaraanFormView(this, "Tambah");
        });

        btnEdit.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(null,
                        "Pilih data terlebih dahulu!");

            } else {

                int id = Integer.parseInt(
                        table.getValueAt(row, 0).toString()
                );

                String plat = table.getValueAt(row, 1).toString();
                String jenis = table.getValueAt(row, 2).toString();
                String merk = table.getValueAt(row, 3).toString();
                
                dispose();
                new KendaraanFormView(
                        this,
                        "Edit",
                        id,
                        plat,
                        jenis,
                        merk
                );
            }
        });

        btnKembali.addActionListener(e -> {
            dispose();
            new MenuView("Admin");
        });

        new KendaraanController(this);

        setVisible(true);
    }
}
