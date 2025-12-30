package com.example.miniprojetgestionacademique.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.example.miniprojetgestionacademique.model.eleve;
import com.example.miniprojetgestionacademique.dao.impCours;
import com.example.miniprojetgestionacademique.model.cours;
import com.example.miniprojetgestionacademique.util.DBConnection;

public class impEleve implements crud<eleve> {

    @Override
    public void create(eleve objet) throws SQLException {
        Connection Myconnection = DBConnection.getInstance().getConnection();
        String Req = "INSERT INTO eleve (matricule, nom, prenom, email, filiere_id) VALUES (?,?,?,?,?)";
        PreparedStatement pst = null;

        try {
            pst = Myconnection.prepareStatement(Req);
            pst.setString(1, objet.getMatricule());
            pst.setString(2, objet.getNom());
            pst.setString(3, objet.getPrenom());
            pst.setString(4, objet.getEmail());
            pst.setInt(5, objet.getFiliereId());
            pst.executeUpdate();
            System.out.println("Eleve ajouté avec succès");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void update(eleve objet) throws SQLException {
        Connection Myconnection = DBConnection.getInstance().getConnection();
        String Req = "UPDATE eleve SET matricule=?, nom=?, prenom=?, email=?, filiere_id=? WHERE id=?";
        PreparedStatement pst = null;

        try {
            pst = Myconnection.prepareStatement(Req);
            pst.setString(1, objet.getMatricule());
            pst.setString(2, objet.getNom());
            pst.setString(3, objet.getPrenom());
            pst.setString(4, objet.getEmail());
            pst.setInt(5, objet.getFiliereId());
            pst.setInt(6, objet.getId());
            pst.executeUpdate();
            System.out.println("Eleve modifié avec succès");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void delete(Integer id) throws SQLException {
        Connection Myconnection = DBConnection.getInstance().getConnection();
        String Req = "DELETE FROM eleve WHERE id=?";
        PreparedStatement pst = null;

        try {
            pst = Myconnection.prepareStatement(Req);
            pst.setInt(1, id);
            pst.executeUpdate();
            System.out.println("Eleve supprimé avec succès");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public eleve getById(Integer id) throws SQLException {
        Connection Myconnection = DBConnection.getInstance().getConnection();
        String Req = "SELECT * FROM eleve WHERE id=?";
        PreparedStatement pst = null;
        ResultSet rs = null;
        eleve objet = null;

        try {
            pst = Myconnection.prepareStatement(Req);
            pst.setInt(1, id);
            rs = pst.executeQuery();

            if (rs.next()) {
                objet = new eleve();
                objet.setId(rs.getInt("id"));
                objet.setMatricule(rs.getString("matricule"));
                objet.setNom(rs.getString("nom"));
                objet.setPrenom(rs.getString("prenom"));
                objet.setEmail(rs.getString("email"));
                objet.setFiliereId(rs.getInt("filiere_id"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return objet;
    }

    @Override
    public List<eleve> getAll() throws SQLException {
        List<eleve> eleves = new ArrayList<>();
        Connection Myconnection = DBConnection.getInstance().getConnection();
        String Req = "SELECT * FROM eleve";
        Statement st = null;
        ResultSet rs = null;

        try {
            st = Myconnection.createStatement();
            rs = st.executeQuery(Req);

            while (rs.next()) {
                eleve e = new eleve();
                e.setId(rs.getInt("id"));
                e.setMatricule(rs.getString("matricule"));
                e.setNom(rs.getString("nom"));
                e.setPrenom(rs.getString("prenom"));
                e.setEmail(rs.getString("email"));
                e.setFiliereId(rs.getInt("filiere_id"));

                eleves.add(e);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(eleves);
        return eleves;
    }


    public void inscription_cours(Integer id,List<Integer> CoursIDs) throws SQLException{
        String req = "insert into eleve_cours (eleve_id,cours_id) values (?,?) ";
        Connection Myconnection = DBConnection.getInstance().getConnection();
        PreparedStatement pst = null;
        
        try{
            
            Myconnection.setAutoCommit(false);
            pst = Myconnection.prepareStatement(req);
            pst.setInt(1, id);
            System.out.println("id eleve"+ id);
            for(Integer id_cours:CoursIDs){
                pst.setInt(2, id_cours);
                pst.executeUpdate();
                System.out.println("id cours"+ id_cours);
            }
            Myconnection.commit();
            System.out.println("Transaction Confirmé : " );
        }catch (SQLException e) {

        // 5. Annuler toute l'opération en cas d'erreur
        Myconnection.rollback();
        System.out.println("Transaction annulée : " + e.getMessage());

    } finally {

        // 6. Nettoyage
        if (pst != null) pst.close();
        Myconnection.setAutoCommit(true); 
    }

    }


    public List<cours> get_cours_selon_filiere(Integer id) throws SQLException{
        String req =  """
        SELECT c.id, c.code, c.intitule
        FROM cours c
        JOIN filiere_cours fc ON fc.id_cours = c.id
        JOIN eleve e ON e.filiere_id = fc.id_filiere
        WHERE e.id = ?
    """;
        Connection Myconnection = DBConnection.getInstance().getConnection();
        PreparedStatement pst = null;
        ResultSet rs = null;
        List<cours> lescours =  new ArrayList<>();
        try{
            pst = Myconnection.prepareStatement(req);
            pst.setInt(1, id);
            rs = pst.executeQuery();
            while(rs.next()){
                cours e = new cours();
                e.setCode(rs.getInt("code"));
                e.setId(rs.getInt("id"));
                e.setIntitule(rs.getString("intitule"));
                lescours.add(e);
            }
             System.out.println("cours !! ::: "+ lescours);
        }catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return lescours;
        
    }
}
