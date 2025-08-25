package com.code.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.code.model.Product;

@Repository
public class ProductDAO {
	@Autowired 
	private JdbcTemplate jdbcTemplate;
	
	private Product map(ResultSet rs, int rowNum) throws SQLException {
        Product p = new Product();
        p.setId(rs.getInt("id"));
        p.setpName(rs.getString("pname"));
        p.setPrice(rs.getInt("price"));
        return p;
    }
	
	public List<Product> getAllProducts(){
		String str = "SELECT id, pname, price from product order by id";
		return jdbcTemplate.query(str, this :: map);
	}
	
	public int saveProduct(Product product) {
		String sql = " INSERT INTO PRODUCT (id, pName, price) VALUES (?, ?, ?)";
		return jdbcTemplate.update(sql, product.getId(), product.getpName(), product.getPrice());	
	}
	
	
}
