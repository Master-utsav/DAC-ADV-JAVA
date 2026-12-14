package org.utsav.web.api.transaction;

import java.io.IOException;

import org.hibernate.SessionFactory;
import org.utsav.web.dao.card.ICard;
import org.utsav.web.dao.card.ICardImpl;
import org.utsav.web.entity.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/update-balance")
public class UpdateCardBalance extends HttpServlet {
    private static final long serialVersionUID = 1L;
    ICard cardDao;
    
    @Override
    public void init(ServletConfig config) throws ServletException {
    	super.init(config);
    	cardDao = new ICardImpl(config);
    }
    

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

//        SessionFactory sessionFactory = (SessionFactory) getServletContext().getAttribute("hibernateFactory");
        RequestDispatcher dispatcher = request.getRequestDispatcher("/checkout.jsp");

//        if (sessionFactory == null) {
//            request.setAttribute("error", "Database connection unavailable.");
//            dispatcher.forward(request, response);
//            return;
//        }

        try {
            int cardId = Integer.parseInt(request.getParameter("cardId"));
            double addAmount = Double.parseDouble(request.getParameter("addAmount"));

            if (addAmount <= 0) {
                request.setAttribute("error", "Top-up amount must be greater than zero.");
                dispatcher.forward(request, response);
                return;
            }

            boolean updated = cardDao.addAmount(addAmount, cardId);

            if (updated) {
                request.setAttribute("success", String.format("Added ₹%.2f to your card balance.", addAmount));
            } else {
                request.setAttribute("error", "Could not update balance. Card not found.");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Please enter a valid numeric amount to add.");
        }

        dispatcher.forward(request, response);
    }
}