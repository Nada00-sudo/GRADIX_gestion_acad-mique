package com.example.miniprojetgestionacademique.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


import com.example.miniprojetgestionacademique.model.filiere;
import com.example.miniprojetgestionacademique.util.DBConnection;

public class impFiliere implements crud<filiere>{
    @Override
    public void create(filiere objet) throws SQLException{
        Connection Myconnection= DBConnection.getInstance().getConnection();
        String Req="insert into filiere (code,nom,description ) values(?,?,?)";
        PreparedStatement pst=null;
        try {
            pst = Myconnection.prepareStatement(Req);
            pst.setInt(1,objet.getCode());
            pst.setString(2,objet.getNom());
            pst.setString(3,objet.getDescription());
            pst.executeUpdate();
            System.out.println("Added with success");
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void update(filiere objet) throws SQLException{
        Connection Myconnection= DBConnection.getInstance().getConnection();
        String Req="update filiere set code=?,nom=?,description=? where id=? ";
        PreparedStatement pst=null;
        try {
            pst = Myconnection.prepareStatement(Req);
            pst.setInt(1,objet.getCode());
            pst.setString(2,objet.getNom());
            pst.setString(3,objet.getDescription());
            pst.setInt(4,objet.getId());
            pst.executeUpdate();
            System.out.println("Updated with success");
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void delete(Integer id) throws SQLException{
        Connection Myconnection= DBConnection.getInstance().getConnection();
        String Req="delete from filiere where id=?  ";
        PreparedStatement pst=null;
        try {
            pst = Myconnection.prepareStatement(Req);
            pst.setInt(1,id);
            pst.executeUpdate();
            System.out.println("Updated with success");
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public filiere getById(Integer id) throws SQLException{
        Connection Myconnection= DBConnection.getInstance().getConnection();
        String Req="SELECT id, nom, code, description FROM filiere WHERE id = ?";
        PreparedStatement pst=null;
        ResultSet rs = null;
        filiere objet=null;
        try {
            pst = Myconnection.prepareStatement(Req);
            pst.setInt(1,id);
            rs=pst.executeQuery();
            if (rs.next()) {
                objet = new filiere();
                objet.setId(rs.getInt("id"));
                objet.setCode(rs.getInt("code"));
                objet.setNom(rs.getString("nom"));
                objet.setDescription(rs.getString("description"));
            }
            
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return objet;
    }

    @Override
    public List<filiere> getAll() throws SQLException {
        List<filiere> filieres = new ArrayList<>();
        Connection Myconnection = DBConnection.getInstance().getConnection();
        String Req = "SELECT * FROM filiere";
        Statement st = null;
        ResultSet rs = null;

    try {
        st = Myconnection.createStatement();
        rs = st.executeQuery(Req);
        while(rs.next()){
             filiere e = new filiere();

            e.setId(rs.getInt("id"));
            e.setCode(rs.getInt("code"));
            e.setNom(rs.getString("nom"));
            e.setDescription(rs.getString("description"));

            filieres.add(e);
        }
    }
    catch (SQLException e) {
        System.out.println(e.getMessage());
    }

    System.out.println("Hello");
    System.out.println(filieres);
    return filieres;

    }
    public void implementation_cours_fil(Integer id_fil,Integer id_cours) throws SQLException{
        Connection Myconnection = DBConnection.getInstance().getConnection();
        String Req = "insert into filiere_cours (id_filiere,id_cours) values (?,?)";
        PreparedStatement pst=null;
        try{
            pst = Myconnection.prepareStatement(Req);
        pst.setInt(1,id_fil);
        pst.setInt(2,id_cours);
        pst.executeUpdate();
        }catch(SQLException e) {
        System.out.println(e.getMessage());
    }
        

    }


}
