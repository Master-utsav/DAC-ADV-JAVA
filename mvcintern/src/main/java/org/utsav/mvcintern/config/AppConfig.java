package org.utsav.mvcintern.config;


import java.util.Locale;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.CookieLocaleResolver;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.utsav.mvcintern.model.Product;
import org.utsav.mvcintern.model.User;



@Configuration
@ComponentScan(basePackages = {"org.utsav.mvcintern"})
@PropertySource("classpath:application.properties")
//@PropertySource("classpath:production.properties")
@EnableWebMvc
public class AppConfig implements WebMvcConfigurer {
	
	@Autowired
	Environment env;
	
	@Bean
	public User objUser() {
		return new User();
	}
	
	@Bean
	public Product objProduct() {
		return new Product();
	}
	
	@Bean
    public ViewResolver viewResolver() {
		System.out.println("Resolver called");
        InternalResourceViewResolver resolver = new InternalResourceViewResolver();
        resolver.setPrefix("/WEB-INF/views/");
        resolver.setSuffix(".jsp");
        return resolver;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
    	System.out.println("resource handler called");
        registry.addResourceHandler("/css/**")
                .addResourceLocations("/css/");
    }
    
    @Bean
    public LocaleResolver localeResolver() {
        CookieLocaleResolver resolver = new CookieLocaleResolver();
        resolver.setDefaultLocale(Locale.ENGLISH);
        return resolver;
    }

    @Bean
    public LocaleChangeInterceptor localeChangeInterceptor() {
        LocaleChangeInterceptor interceptor = new LocaleChangeInterceptor();
        interceptor.setParamName("lang");
        return interceptor;
    }

    @Bean
    public MessageSource messageSource() {
        ResourceBundleMessageSource source = new ResourceBundleMessageSource();
        source.setBasename("messages");
        source.setDefaultEncoding("UTF-8");
        source.setDefaultLocale(Locale.ENGLISH);
        return source;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(localeChangeInterceptor());
    }
    
    @Bean
    public DataSource dataSource(
    		@Value("${spring.datasource.driverClassName}") String driverClassName,
    		@Value("${spring.datasource.url}") String url,
    		@Value("${spring.datasource.username}") String username,
    		@Value("${spring.datasource.password}") String password) {
    	
    	System.out.println(url);
    	System.out.println("datasoruce called");
        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setDriverClassName(driverClassName);
        ds.setUrl(url);
        ds.setUsername(username);
        ds.setPassword(password);
        return ds;
    }
    
//    @Bean
//    public MysqlDataSource dataSource(@Value("${spring.datasource.host}") String host,
//            @Value("${spring.datasource.port}") int port,
//            @Value("${spring.datasource.name}") String name,
//            @Value("${spring.datasource.user}") String user,
//            @Value("${spring.datasource.password}") String password) throws SQLException {
//
//        MysqlDataSource mysqlDataSource = new MysqlDataSource();
//        mysqlDataSource.setServerName(host);
//        mysqlDataSource.setPortNumber(port);
//        mysqlDataSource.setDatabaseName(name);
//        mysqlDataSource.setUser(user);
//        mysqlDataSource.setPassword(password);
//        mysqlDataSource.setSslMode("VERIFY_IDENTITY");
//        
//        return mysqlDataSource;
//    }


	@Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}
