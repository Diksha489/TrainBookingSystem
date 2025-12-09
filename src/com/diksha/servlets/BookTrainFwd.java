package com.diksha.servlets;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.diksha.constant.UserRole;
import com.diksha.utility.TrainUtil;

@WebServlet("/booktrainfwd")
public class BookTrainFwd extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {

        res.setContentType("text/html");
        TrainUtil.validateUserAuthorization(req, UserRole.CUSTOMER);

        // Read values from previous page
        String trainNo = req.getParameter("trainnumber");
        String journeyDate = req.getParameter("journeydate");
        String seatsStr = req.getParameter("seats");
        String seatClass = req.getParameter("class");

        // Convert seats safely
        Integer seats = null;
        try {
            seats = Integer.parseInt(seatsStr);
        } catch (Exception e) {
            seats = 0;  // fallback to avoid null crashes
        }

        // Store in ServletContext
        ServletContext sct = req.getServletContext();
        sct.setAttribute("trainnumber", trainNo);
        sct.setAttribute("journeydate", journeyDate);
        sct.setAttribute("seats", seats);   // ✔ store as Integer
        sct.setAttribute("class", seatClass);

        // Move to booking page
        RequestDispatcher rd = req.getRequestDispatcher("BookTrains.html");
        rd.forward(req, res);
    }
}
