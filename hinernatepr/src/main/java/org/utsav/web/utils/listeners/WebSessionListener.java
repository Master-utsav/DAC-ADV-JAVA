package org.utsav.web.utils.listeners;

import java.util.ArrayList;
import java.util.List;

import org.utsav.web.dao.cart.ICart;
import org.utsav.web.dao.cart.ICartImpl;
import org.utsav.web.dao.cartitems.ICartItems;
import org.utsav.web.dao.cartitems.ICartItemsImpl;
import org.utsav.web.entity.CartItems;
import org.utsav.web.entity.User;

import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpSessionAttributeListener;
import jakarta.servlet.http.HttpSessionBindingEvent;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@WebListener
public class WebSessionListener implements HttpSessionListener, HttpSessionAttributeListener {

	@Override
	public void sessionCreated(HttpSessionEvent se) {
		HttpSession session = se.getSession();
		session.setAttribute("cart", new ArrayList<CartItems>());
	}

	// Fires automatically when your LoginServlet calls session.setAttribute("user", user)
	@Override
	public void attributeAdded(HttpSessionBindingEvent event) {
		if ("user".equals(event.getName()) && event.getValue() instanceof User) {
			loadUserCartIntoSession(event.getSession(), (User) event.getValue());
		}
	}

	@Override
	public void attributeReplaced(HttpSessionBindingEvent event) {
		if ("user".equals(event.getName())) {
			Object newUser = event.getSession().getAttribute("user");
			if (newUser instanceof User) {
				loadUserCartIntoSession(event.getSession(), (User) newUser);
			}
		}
	}

	private void loadUserCartIntoSession(HttpSession session, User user) {
		if (user == null || "ADMIN".equalsIgnoreCase(user.getRole())) {
			return;
		}

		try {
			ServletContext context = session.getServletContext();
			ICart cartDao = new ICartImpl(context);
			ICartItems cartItemsDao = new ICartItemsImpl(context);

			int cartId = cartDao.getCartId(user.getUserId());
			List<CartItems> dbCartItems = cartItemsDao.getAllCartItems(cartId);

			session.setAttribute("cartId", cartId);
			session.setAttribute("cart", (dbCartItems != null) ? dbCartItems : new ArrayList<CartItems>());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public void sessionDestroyed(HttpSessionEvent se) {
		HttpSession session = se.getSession();

		try {
			Object userObj = session.getAttribute("user");
			Object cartIdObj = session.getAttribute("cartId");
			List<CartItems> cartItems = (List<CartItems>) session.getAttribute("cart");

			ServletContext context = session.getServletContext();
			ICart cartDao = new ICartImpl(context);
			ICartItems cartItemsDao = new ICartItemsImpl(context);

			Integer cartId = null;
			if (cartIdObj instanceof Integer) {
				cartId = (Integer) cartIdObj;
			} else if (userObj instanceof User) {
				User user = (User) userObj;
				if (!"ADMIN".equalsIgnoreCase(user.getRole())) {
					cartId = cartDao.getCartId(user.getUserId());
				}
			}

			if (cartId != null && cartItems != null) {
				// Clear previous snapshot so updated quantities / removals do not duplicate rows
				cartItemsDao.removeFromCart(cartId);

				if (!cartItems.isEmpty()) {
					cartItemsDao.addToCart(cartItems);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				session.removeAttribute("cart");
				session.removeAttribute("cartId");
			} catch (IllegalStateException ignored) {
				// Session already invalidated
			}
		}
	}
}