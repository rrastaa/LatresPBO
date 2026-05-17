package DAO;

import Connection.DBConnection;
import Model.Sopir;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class SopirDAO {

    Connection conn = DBConnection.Connect();

    public void tampilData(JTable table) {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("No SIM");
        model.addColumn("No HP");

        try {

            String query = "SELECT * FROM sopir";

            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("no_sim"),
                    rs.getString("no_hp")
                });
            }

            table.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void insert(Sopir s) {

        try {

            String query = "INSERT INTO sopir VALUES(NULL, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, s.getNama());
            ps.setString(2, s.getNoSim());
            ps.setString(3, s.getNoHp());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(int id, Sopir s) {

        try {

            String query = "UPDATE sopir SET nama=?, no_sim=?, no_hp=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, s.getNama());
            ps.setString(2, s.getNoSim());
            ps.setString(3, s.getNoHp());
            ps.setInt(4, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {

        try {

            String query = "DELETE FROM sopir WHERE id=?";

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
        model.addColumn("Nama");
        model.addColumn("No SIM");
        model.addColumn("No HP");

        try {

            String query = "SELECT * FROM sopir WHERE nama LIKE ? OR no_sim LIKE ?";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("no_sim"),
                    rs.getString("no_hp")
                });
            }

            table.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
