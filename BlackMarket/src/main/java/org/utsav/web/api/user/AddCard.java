package org.utsav.web.api.user;

import java.io.IOException;

import org.hibernate.SessionFactory;
import org.utsav.web.dao.card.ICard;
import org.utsav.web.dao.card.ICardImpl;
import org.utsav.web.entity.Card;
import org.utsav.web.entity.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/add-card")
public class AddCard extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    ICard cardDao;
    public void init(ServletConfig config) throws ServletException {
    	super.init(config);
    	cardDao = new ICardImpl(config);
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }
        RequestDispatcher dispatcher = request.getRequestDispatcher("/add-card.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        SessionFactory sessionFactory = (SessionFactory) getServletContext().getAttribute("hibernateFactory");
        RequestDispatcher dispatcher = request.getRequestDispatcher("/add-card.jsp");

        if (sessionFactory == null) {
            request.setAttribute("error", "Database session is unavailable. Please try again later.");
            dispatcher.forward(request, response);
            return;
        }

        String cardHolderName = trim(request.getParameter("cardHolderName"));
        String cardNumber = trim(request.getParameter("cardNumber")).replaceAll("\\s+", "");
        String expiryDate = trim(request.getParameter("expiryDate"));
        String cvv = trim(request.getParameter("cvv"));
        String balanceStr = trim(request.getParameter("balance"));

        if (cardHolderName.isEmpty() || !cardNumber.matches("\\d{16}")
                || !expiryDate.matches("(0[1-9]|1[0-2])/\\d{2}") || !cvv.matches("\\d{3,4}")) {
            request.setAttribute("error", "Please enter valid card details (16-digit number, MM/YY expiry, 3-4 digit CVV).");
            dispatcher.forward(request, response);
            return;
        }

        double balance;
        try {
            balance = Double.parseDouble(balanceStr);
            if (balance < 0) {
                request.setAttribute("error", "Initial balance cannot be negative.");
                dispatcher.forward(request, response);
                return;
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid balance amount.");
            dispatcher.forward(request, response);
            return;
        }

        
        boolean added = cardDao.createUserCard(cardHolderName, cardNumber, expiryDate, cvv, balance, user.getUserId());
        if (added) {
            request.setAttribute("success", "Card ending in " + cardNumber.substring(12) + " added successfully.");
        } else {
            request.setAttribute("error", "Failed to add card. This card number may already exist.");
        }

        dispatcher.forward(request, response);
    }

    private String trim(String value) {
        return value == null ? "" : value.trim();
    }
}