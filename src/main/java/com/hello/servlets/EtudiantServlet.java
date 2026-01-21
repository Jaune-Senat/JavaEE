package com.hello.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.hello.dao.EtudiantDAO;
import com.hello.models.Etudiant;

/**
 * Servlet implementation class EtudiantServlet
 */
@WebServlet("/etudiant")
public class EtudiantServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    private EtudiantDAO etudiantDAO;
    
    public void init() {
    	etudiantDAO = new EtudiantDAO();
    }
	
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// liste d'étudiants
        List<Etudiant> etudiants = new ArrayList<>();
        etudiants.add(new Etudiant("Dupont", "Jean", 20, 15.5));
        etudiants.add(new Etudiant("Martin", "Marie", 19, 17.2));
        etudiants.add(new Etudiant("Bernard", "Paul", 21, 12.8));
        etudiants.add(new Etudiant("Dubois", "Sophie", 20, 14.3));
        etudiants.add(new Etudiant("Laurent", "Luc", 22, 9.5));
        
        // Passer la liste à la JSP
        request.setAttribute("etudiants",etudiantDAO.getAllEtudiants());
        
        this.getServletContext().getRequestDispatcher("/WEB-INF/etudiants.jsp").forward(request, response);
		
		//request.getRequestDispatcher("/WEB-INF/etudiants.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Récupérer les paramètres du formulaire
		String nom = request.getParameter("nom");
		String prenom = request.getParameter("prenom");
		int age = Integer.parseInt(request.getParameter("age"));
		double moyenne = Double.parseDouble(request.getParameter("moyenne"));
		
		Etudiant etudiant = new Etudiant(nom, prenom, age, moyenne);
		
		if(etudiantDAO.addEtudiant(etudiant)) {
			request.setAttribute("message", "L'ajout est fait");
			
		}else {
			request.setAttribute("erreur", "Problème lors de l'ajout");
		}
		
		doGet(request, response);
	}

}
