package com.diksha.servlets;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.diksha.constant.UserRole;
import com.diksha.utility.TrainUtil;

@WebServlet("/payment")
public class BookTrainPayment extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse res) 
            throws IOException, ServletException {

        res.setContentType("text/html");
        TrainUtil.validateUserAuthorization(req, UserRole.CUSTOMER);

        // Read values from previous form
        String trainNo = req.getParameter("trainnumber");
        String journeyDate = req.getParameter("journeydate"); // yyyy-MM-dd
        String seats = req.getParameter("seats");
        String seatClass = req.getParameter("class");
		String berth = req.getParameter("berth");

        // Send these safely to Payment.jsp
        req.setAttribute("trainnumber", trainNo);
        req.setAttribute("journeydate", journeyDate);
        req.setAttribute("seats", seats);
        req.setAttribute("class", seatClass);
		req.setAttribute("berth", berth);

        // Forward to JSP
        RequestDispatcher rd = req.getRequestDispatcher("Payment.jsp");
        rd.forward(req, res);
    }
}
