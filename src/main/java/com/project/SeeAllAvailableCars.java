package com.project;

import java.io.IOException;
import java.io.PrintWriter;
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
@WebServlet("/seeallavailablecars")
public class SeeAllAvailableCars extends HttpServlet {
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Companyapp");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	et.begin();
	String query="Select c from Car c where c.status ='available'";
	List<Car> allcars=em.createQuery(query).getResultList();
	PrintWriter p=resp.getWriter();
	p.print(allcars);
	et.commit();
	
	req.setAttribute("carlist",allcars );
	RequestDispatcher red=req.getRequestDispatcher("Available.jsp");
	red.forward(req, resp);
	
	
	
}
}
