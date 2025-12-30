package com.example.miniprojetgestionacademique.dao;

import com.example.miniprojetgestionacademique.model.cours;
import com.example.miniprojetgestionacademique.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class impCours implements crud<cours> {

    private final Connection conn;

    public impCours() throws SQLException {
        conn = DBConnection.getInstance().getConnection();
    }

    @Override
    public void create(cours c) throws SQLException {
        String sql = "INSERT INTO cours(code, intitule) VALUES (?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, c.getCode());
        ps.setString(2, c.getIntitule());
        ps.executeUpdate();
    }

    @Override
    public void update(cours c) throws SQLException {
        String sql = "UPDATE cours SET code=?, intitule=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, c.getCode());
        ps.setString(2, c.getIntitule());
        ps.setInt(3, c.getId());
        ps.executeUpdate();
    }

    @Override
    public void delete(Integer id) throws SQLException {
        String sql = "DELETE FROM cours WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    @Override
    public cours getById(Integer id) throws SQLException {
        String sql = "SELECT * FROM cours WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new cours(
                rs.getInt("id"),
                rs.getInt("code"),
                rs.getString("intitule")
            );
        }
        return null;
    }

    @Override
    public List<cours> getAll() throws SQLException {
        List<cours> list = new ArrayList<>();
        String sql = "SELECT * FROM cours";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(new cours(
                rs.getInt("id"),
                rs.getInt("code"),
                rs.getString("intitule")
            ));
        }
        return list;
    }
    

}
