package com.example.miniprojetgestionacademique.dao;

import com.example.miniprojetgestionacademique.model.dossieradministratif;
import com.example.miniprojetgestionacademique.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class impDossierAdministratif implements crud<dossieradministratif> {

    private final Connection conn;

    public impDossierAdministratif() throws SQLException {
        conn = DBConnection.getInstance().getConnection();
    }

    @Override
    public void create(dossieradministratif d) throws SQLException {
        String sql = """
            INSERT INTO dossieradministratif
            (numero_inscription, date_creation, eleve_id)
            VALUES (?, ?, ?)
        """;
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, d.getNumeroInscription());
        ps.setDate(2, Date.valueOf(d.getDateCreation()));
        ps.setInt(3, d.getEleveId());
        ps.executeUpdate();
    }

    @Override
    public void update(dossieradministratif d) throws SQLException {
        String sql = """
            UPDATE dossieradministratif
            SET numero_inscription = ?, date_creation = ?, eleve_id = ?
            WHERE id = ?
        """;
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, d.getNumeroInscription());
        ps.setDate(2, Date.valueOf(d.getDateCreation()));
        ps.setInt(3, d.getEleveId());
        ps.setInt(4, d.getId());
        ps.executeUpdate();
    }

    @Override
    public void delete(Integer id) throws SQLException {
        String sql = "DELETE FROM dossieradministratif WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    @Override
    public dossieradministratif getById(Integer id) throws SQLException {
        String sql = "SELECT * FROM dossieradministratif WHERE eleve_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new dossieradministratif(
                rs.getInt("id"),
                rs.getInt("numero_inscription"),
                rs.getDate("date_creation").toLocalDate(),
                rs.getInt("eleve_id")
            );
        }
        return null;
    }

    @Override
    public List<dossieradministratif> getAll() throws SQLException {
        List<dossieradministratif> list = new ArrayList<>();
        String sql = "SELECT * FROM dossieradministratif";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(new dossieradministratif(
                rs.getInt("id"),
                rs.getInt("numero_inscription"),
                rs.getDate("date_creation").toLocalDate(),
                rs.getInt("eleve_id")
            ));
        }
        return list;
    }
}
