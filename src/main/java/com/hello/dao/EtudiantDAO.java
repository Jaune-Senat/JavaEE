package com.hello.dao;
 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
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
	
	public List[] getAll() {
		
	}
	
}
 
 