package org.hamza.web.listener;

import java.util.Enumeration;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;


@WebListener
public class WebSessionListener implements HttpSessionListener{

	@Override
	public void sessionCreated(HttpSessionEvent se) {
		System.out.println("session cretaed" + "  ");
		Enumeration<String> ss = se.getSession().getAttributeNames();
		
		while(ss.hasMoreElements()) {
			System.out.println(ss.nextElement());
		}
	}

	@Override
	public void sessionDestroyed(HttpSessionEvent se) {
		System.out.println("session destroyed" + se.getSession().getAttribute("user"));
	}
	

}
