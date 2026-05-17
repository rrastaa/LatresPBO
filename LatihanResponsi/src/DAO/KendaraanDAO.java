package DAO;

import Connection.DBConnection;
import Model.Kendaraan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class KendaraanDAO {

    Connection conn = DBConnection.Connect();

    public void tampilData(JTable table) {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Plat Nomor");
        model.addColumn("Jenis");
        model.addColumn("Merk");

        try {

            String query = "SELECT * FROM kendaraan";

            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("plat_nomor"),
                    rs.getString("jenis"),
                    rs.getString("merk")
                });
            }

            table.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void insert(Kendaraan k) {

        try {

            String query = "INSERT INTO kendaraan VALUES(NULL, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, k.getPlatNomor());
            ps.setString(2, k.getJenis());
            ps.setString(3, k.getMerk());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(int id, Kendaraan k) {

        try {

            String query = "UPDATE kendaraan SET plat_nomor=?, jenis=?, merk=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, k.getPlatNomor());
            ps.setString(2, k.getJenis());
            ps.setString(3, k.getMerk());
            ps.setInt(4, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {

        try {

            String query = "DELETE FROM kendaraan WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void search(JTable table, String keyword) {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Plat Nomor");
        model.addColumn("Jenis");
        model.addColumn("Merk");

        try {

            String query = "SELECT * FROM kendaraan WHERE plat_nomor LIKE ? OR merk LIKE ?";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("plat_nomor"),
                    rs.getString("jenis"),
                    rs.getString("merk")
                });
            }

            table.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



