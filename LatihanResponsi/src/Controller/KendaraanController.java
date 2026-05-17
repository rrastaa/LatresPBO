package Controller;

import DAO.KendaraanDAO;
import Model.Kendaraan;
import View.KendaraanFormView;
import View.KendaraanView;
import javax.swing.JOptionPane;

public class KendaraanController {

    KendaraanView view;
    KendaraanFormView form;
    KendaraanDAO dao;

    public KendaraanController(KendaraanView view) {

        this.view = view;

        dao = new KendaraanDAO();

        dao.tampilData(view.table);

        view.btnHapus.addActionListener(e -> hapus());

        view.btnCari.addActionListener(e -> cari());
    }

    public KendaraanController(KendaraanFormView form) {

        this.form = form;

        dao = new KendaraanDAO();

        form.btnSimpan.addActionListener(e -> {

            if (form.mode.equals("Tambah")) {
                tambah();
            } else {
                edit();
            }
        });
    }

    public void tambah() {

        Kendaraan k = new Kendaraan(
                form.tfPlat.getText(),
                form.tfJenis.getText(),
                form.tfMerk.getText()
        );

        dao.insert(k);

        JOptionPane.showMessageDialog(null,
                "Data berhasil ditambah!");

        form.dispose();
        new KendaraanView();
    }

    public void edit() {

        Kendaraan k = new Kendaraan(
                form.tfPlat.getText(),
                form.tfJenis.getText(),
                form.tfMerk.getText()
        );

        dao.update(form.id, k);

        JOptionPane.showMessageDialog(null,
                "Data berhasil diupdate!");

        form.dispose();
        new KendaraanView();
    }

    public void hapus() {

        int row = view.table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(null,
                    "Pilih data terlebih dahulu!");

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                null,
                "Yakin ingin menghapus data?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            int id = Integer.parseInt(
                    view.table.getValueAt(row, 0).toString()
            );

            dao.delete(id);

            dao.tampilData(view.table);

            JOptionPane.showMessageDialog(null,
                    "Data berhasil dihapus!");
        }
    }

    public void cari() {

        String keyword = view.tfSearch.getText();

        dao.search(view.table, keyword);
    }
}