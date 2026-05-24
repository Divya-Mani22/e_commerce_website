package com.shop;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class PaymentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get payment amount from form
        String amount = request.getParameter("amount");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Normally, here you would integrate with a payment gateway like Razorpay or PayPal
        out.println("<html><body style='font-family:Arial; text-align:center;'>");
        out.println("<h2>Payment Successful!</h2>");
        out.println("<p>Thank you for your purchase of ₹" + amount + ".</p>");
        out.println("<a href='sho.html'>Back to Shop</a>");
        out.println("</body></html>");
    }
}
