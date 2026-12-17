package org.utsav.web.config;

import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.utsav.web.dao.UserDao;
import org.utsav.web.dao.UserDaoImpl;

@Configuration
@ComponentScan(basePackages = { "com.batch1" })
public class AppConfiguration {

	@Bean(destroyMethod = "close")
	public SessionFactory getSessionFactory() {
		return new org.hibernate.cfg.Configuration().configure().buildSessionFactory();
	}
	
	
}