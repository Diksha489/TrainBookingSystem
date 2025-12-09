package com.diksha.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.diksha.beans.HistoryBean;
import com.diksha.beans.TrainBean;
import com.diksha.beans.TrainException;
import com.diksha.constant.ResponseCode;
import com.diksha.constant.UserRole;
import com.diksha.service.BookingService;
import com.diksha.service.TrainService;
import com.diksha.service.impl.BookingServiceImpl;
import com.diksha.service.impl.TrainServiceImpl;
import com.diksha.utility.TrainUtil;

@WebServlet("/booktrains")
public class BookTrains extends HttpServlet {

    private TrainService trainService = new TrainServiceImpl();
    private BookingService bookingService = new BookingServiceImpl();

    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        TrainUtil.validateUserAuthorization(req, UserRole.CUSTOMER);

        // Show User Home Header
        RequestDispatcher rd = req.getRequestDispatcher("UserHome.html");
        rd.include(req, res);

        try {
            // ❌ Previously taken from ServletContext (WRONG)
            // ✔ Now take directly from Payment.jsp POST (CORRECT)
            String trainNo = req.getParameter("trainnumber");
            String journeyDate = req.getParameter("journeydate"); // yyyy-MM-dd
            String seatsStr = req.getParameter("seats");
            String seatClass = req.getParameter("class");

            if (trainNo == null || journeyDate == null || seatsStr == null) {
                pw.println("<div class='tab'><p1 class='menu red'>INVALID BOOKING DATA! Try again.</p1></div>");
                return;
            }

            int seat = Integer.parseInt(seatsStr);

            // Current user email
            String userMailId = TrainUtil.getCurrentUserEmail(req);

            // Fetch train
            TrainBean train = trainService.getTrainById(trainNo);

            if (train == null) {
                pw.println("<div class='tab'><p1 class='menu red'>INVALID TRAIN NUMBER!</p1></div>");
                return;
            }

            int avail = train.getSeats();

            if (seat > avail) {
                pw.println("<div class='tab'><p1 class='menu red'>Only " + avail + " seats available!</p1></div>");
                return;
            }

            // Update train seat count
            avail -= seat;
            train.setSeats(avail);

            String responseCode = trainService.updateTrain(train);

            if (!ResponseCode.SUCCESS.toString().equalsIgnoreCase(responseCode)) {
                pw.println("<div class='tab'><p1 class='menu red'>Transaction Declined. Try Again!</p1></div>");
                return;
            }

            // Booking History
            HistoryBean hb = new HistoryBean();
            Double totalAmount = train.getFare() * seat;

            hb.setAmount(totalAmount);
            hb.setFrom_stn(train.getFrom_stn());
            hb.setTo_stn(train.getTo_stn());
            hb.setTr_no(trainNo);
            hb.setSeats(seat);
            hb.setMailId(userMailId);
            hb.setDate(journeyDate); // ALWAYS yyyy-MM-dd → MySQL OK

            HistoryBean transaction = bookingService.createHistory(hb);

            // SUCCESS MESSAGE
            pw.println("<div class='tab'><p class='menu green'>" + seat
                    + " Seats Booked Successfully!<br/><br/> Transaction ID: "
                    + transaction.getTransId() + "</p></div>");

            pw.println("<div class='tab'><p class='menu'><table>"
                    + "<tr><td>PNR No:</td><td>" + transaction.getTransId() + "</td></tr>"
                    + "<tr><td>Train Name:</td><td>" + train.getTr_name() + "</td>"
                    + "<td>Train No:</td><td>" + trainNo + "</td></tr>"
                    + "<tr><td>From:</td><td>" + hb.getFrom_stn() + "</td>"
                    + "<td>To:</td><td>" + hb.getTo_stn() + "</td></tr>"
                    + "<tr><td>Date:</td><td>" + journeyDate + "</td>"
                    + "<td>Class:</td><td>" + seatClass + "</td></tr>"
                    + "<tr><td>Passengers:</td><td>" + seat + "</td>"
                    + "<td>Amount Paid:</td><td>₹ " + totalAmount + "</td></tr>"
                    + "</table></p></div>");

        } catch (Exception e) {
            e.printStackTrace();
            throw new TrainException(422, this.getClass().getName() + "_FAILED", e.getMessage());
        }
    }
}
