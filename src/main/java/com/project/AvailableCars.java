package com.project;

import java.io.IOException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/available")
public class AvailableCars  extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		EntityManagerFactory emf =		Persistence.createEntityManagerFactory("app");
		EntityManager em =		emf.createEntityManager();
	EntityTransaction et = 	em.getTransaction();
	
			
	et.begin();
	String query  = "FROM Car c WHERE c.status = 'available'";
		List<Car> carlist = em.createQuery(query).getResultList();//it will return us the list type of objects
	et.commit();
	
			req.setAttribute("cars", carlist);
				RequestDispatcher rd =	req.getRequestDispatcher("Available.jsp");
					rd.forward(req, resp);
	}
}
