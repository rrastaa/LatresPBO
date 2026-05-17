package Controller;

import DAO.SopirDAO;
import Model.Sopir;
import View.SopirFormView;
import View.SopirView;
import javax.swing.JOptionPane;

public class SopirController {

    SopirView view;
    SopirFormView form;
    SopirDAO dao;

    public SopirController(SopirView view) {

        this.view = view;

        dao = new SopirDAO();

        dao.tampilData(view.table);

        view.btnHapus.addActionListener(e -> hapus());

        view.btnCari.addActionListener(e -> cari());
    }

    public SopirController(SopirFormView form) {

        this.form = form;

        dao = new SopirDAO();

        form.btnSimpan.addActionListener(e -> {

            if (form.mode.equals("Tambah")) {
                tambah();
            } else {
                edit();
            }
        });
    }

    public void tambah() {

        Sopir s = new Sopir(
                form.tfNama.getText(),
                form.tfSim.getText(),
                form.tfHp.getText()
        );

        dao.insert(s);

        JOptionPane.showMessageDialog(null,
                "Data berhasil ditambah!");

        form.dispose();
        new SopirView();
    }

    public void edit() {

        Sopir s = new Sopir(
                form.tfNama.getText(),
                form.tfSim.getText(),
                form.tfHp.getText()
        );

        dao.update(form.id, s);

        JOptionPane.showMessageDialog(null,
                "Data berhasil diupdate!");

        form.dispose();
        new SopirView();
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