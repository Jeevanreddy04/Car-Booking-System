package com.project;

import java.io.IOException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/BookedCars")
public class BookedCars extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Reuse EMF (do NOT create every request)
    private static EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("Companyapp");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        EntityManager em = null;

        try {
            em = emf.createEntityManager();

            // ----------- GET LIST OF BOOKED CARS -----------
            List<Car> bookedCars = em
                    .createQuery("SELECT c FROM Car c WHERE c.status = 'booked'", Car.class)
                    .getResultList();

            // Pass list to JSP
            req.setAttribute("bookedCars", bookedCars);

            // Forward to JSP
            req.getRequestDispatcher("BookedCars.jsp").forward(req, resp);

        } catch (Exception e) {
            resp.getWriter().println("Error: " + e.getMessage());
            e.printStackTrace();

        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
}
