package org.utsav.mvcintern.repository;

import org.springframework.core.env.Environment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.utsav.mvcintern.model.Product;

import jakarta.annotation.PostConstruct;

import java.util.List;

@Repository
public class ProductRepository {
    
	@Autowired
    private final JdbcTemplate jdbcTemplate;
	
	@Autowired
	private Environment env;
	
	private String getAllOrders;
	
	@PostConstruct
	public void init() {
		getAllOrders = env.getProperty("sql.getAllCategory");
	}

    private static final RowMapper<Product> PRODUCT_ROW_MAPPER = (rs, rowNum) -> new Product(
            rs.getLong("id"),
            rs.getString("name"),
            rs.getString("description"),
            rs.getBigDecimal("price"),
            rs.getInt("stock"),
            rs.getTimestamp("created_at").toLocalDateTime()
    );

    public ProductRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Product> findAll() {
        return jdbcTemplate.query(getAllOrders, PRODUCT_ROW_MAPPER);
    }
}
