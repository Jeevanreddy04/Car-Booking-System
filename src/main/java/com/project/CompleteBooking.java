package com.project;

import java.io.IOException;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/CompleteBooking")
public class CompleteBooking extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("Companyapp");

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        EntityManager em = null;
        EntityTransaction et = null;

        try {
            em = emf.createEntityManager();
            et = em.getTransaction();
            et.begin();

            Long id = Long.parseLong(req.getParameter("carid"));

            Car c1 = em.find(Car.class, id);

            if (c1 != null) {
                c1.setStatus("available");   // <-- make available
                em.merge(c1);
            }

            et.commit();

            // Refresh booked cars page
            resp.sendRedirect("BookedCars");

        } catch (Exception e) {
            if (et != null && et.isActive()) et.rollback();
            e.printStackTrace();
            resp.getWriter().println("Error: " + e.getMessage());

        } finally {
            if (em != null) em.close();
        }
    }
}
