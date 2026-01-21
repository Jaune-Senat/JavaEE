package com.hello.dao;
 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.hello.models.Etudiant;
 
public class EtudiantDAO {
	
	public boolean addEtudiant(Etudiant etudiant) {
        String sql = "INSERT INTO etudiants (nom, prenom, age, moyenne) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, etudiant.getNom());
            pstmt.setString(2, etudiant.getPrenom());
            pstmt.setInt(3, etudiant.getAge());
            pstmt.setDouble(4, etudiant.getMoyenne());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
	
	public List<Etudiant> getAllEtudiants() {
		List<Etudiant> etudiants = new ArrayList<>();
        String sql = "SELECT * FROM etudiants ORDER BY nom";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
              etudiants.add(new Etudiant(rs.getString("nom"),
            		  						rs.getString("prenom"),
											rs.getInt("age"),
											rs.getDouble("moyenne")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return etudiants; 
	}
	
}
 
 