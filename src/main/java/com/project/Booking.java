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

@WebServlet("/booking")
public class Booking extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Create EMF only once
    private static EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("Companyapp");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        EntityManager em = null;
        EntityTransaction et = null;

        try {
            em = emf.createEntityManager();
            et = em.getTransaction();
            et.begin();

            // ----------- FIXED: ID TYPE SHOULD BE LONG -----------
            Long id = Long.parseLong(req.getParameter("carid"));
            Car c1 = em.find(Car.class, id);

            if (c1 != null) {
                c1.setStatus("booked");
                em.merge(c1);
            }

            // ----------- CUSTOMER DETAILS -----------
            String name = req.getParameter("name");
            long phone = Long.parseLong(req.getParameter("phone"));
            String fromDate = req.getParameter("from");
            String toDate = req.getParameter("to");

            Customer customer = new Customer(name, phone, fromDate, toDate);
            em.persist(customer);

            et.commit();

            // ----------- RESPONSE -----------
            resp.setContentType("text/html");
            resp.getWriter().println("<h2>Car booked successfully!</h2>");

        } catch (Exception e) {

            if (et != null && et.isActive()) {
                et.rollback();
            }

            resp.getWriter().println("Error: " + e.getMessage());
            e.printStackTrace();

        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
}
