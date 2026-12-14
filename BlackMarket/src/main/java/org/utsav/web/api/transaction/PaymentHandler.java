package org.utsav.web.api.transaction;

import java.io.IOException;
import java.util.List;
import java.util.Random;

import org.utsav.web.dao.card.ICard;
import org.utsav.web.dao.card.ICardImpl;
import org.utsav.web.dao.order.IOrder;
import org.utsav.web.dao.order.IOrderImpl;
import org.utsav.web.dao.product.IProduct;
import org.utsav.web.dao.product.IProductImpl;
import org.utsav.web.dao.transaction.ITransaction;
import org.utsav.web.dao.transaction.ITransactionImpl;
import org.utsav.web.entity.Card;
import org.utsav.web.entity.CartItems;
import org.utsav.web.entity.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/payment-handler")
public class PaymentHandler extends HttpServlet {
    private static final long serialVersionUID = 1L;
    IProduct productDao;
    ICard cardDao;
    ITransaction transactionDao;
    IOrder orderDao;
   
    @Override
    public void init(ServletConfig config) throws ServletException {
    	super.init(config);
    	productDao = new IProductImpl(config);
    	cardDao = new ICardImpl(config);
    	transactionDao = new ITransactionImpl(config);
    	orderDao = new IOrderImpl(config);
    }
    
    
    @SuppressWarnings("unchecked")
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	boolean	isSuccess = new Random().nextBoolean();
    	
        HttpSession httpSession = request.getSession(false);
        User user = (User) httpSession.getAttribute("user");
        List<CartItems> cartItems = (List<CartItems>) httpSession.getAttribute("cart");

        if (cartItems == null || cartItems.isEmpty()) {
            request.setAttribute("error", "Your cart is empty. Add items before checking out.");
            request.getRequestDispatcher("/checkout.jsp").forward(request, response);
            return;
        }

        String cardIdParam = request.getParameter("cardId");
        if (cardIdParam == null || cardIdParam.trim().isEmpty()) {
            request.setAttribute("error", "Please select a payment card to proceed.");
            request.getRequestDispatcher("/checkout.jsp").forward(request, response);
            return;
        }

        int cardId;
        try {
            cardId = Integer.parseInt(cardIdParam.trim());
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid card selection.");
            request.getRequestDispatcher("/checkout.jsp").forward(request, response);
            return;
        }

        double totalAmount = 0.0;
        for (CartItems item : cartItems) {
            totalAmount += productDao.getProduct(item.getProductId()).getPrice() * item.getQuantity();
        }

       
        Card selectedCard = cardDao.getCardDetails(cardId);

        if (selectedCard == null) {
            request.setAttribute("error", "Selected card was not found for your account.");
            request.getRequestDispatcher("/checkout.jsp").forward(request, response);
            return;
        }

        if (selectedCard.getBalance() < totalAmount) {
            transactionDao.saveFailedTransaction(user.getUserId(), selectedCard.getCardId(), totalAmount, isSuccess);
            request.setAttribute("error", "Failed to create order: insufficient balance");
            RequestDispatcher rd = request.getRequestDispatcher("/checkout.jsp");
            rd.forward(request, response);
            return;
        }
        
        
        int transactionId = transactionDao.saveTransaction(selectedCard.getCardId(), user.getUserId(), totalAmount, isSuccess);
        boolean isTransactionSucceed = transactionDao.isTransactionSuccessfully(transactionId);
        
        // TODO
        if(isTransactionSucceed) {
        	 orderDao.createOrder(user.getUserId(), transactionId, totalAmount);
        	 cartItems.clear();
             httpSession.setAttribute("cart", cartItems);

             request.setAttribute("success", "Payment successful! Your order has been placed.");
             request.getRequestDispatcher("orders.jsp").forward(request, response);
             return;
        }
        else {
        	request.setAttribute("error", "Payment Failed!");
            request.getRequestDispatcher("checkout.jsp").forward(request, response);
            return;
        }
        
               
       
    }

}