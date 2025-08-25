package com.code.configuration;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan(basePackages = "com.code")
public class AppConfig {

    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource ds = new DriverManagerDataSource();
        // Oracle 10g/11g/12c driver class
        ds.setDriverClassName("oracle.jdbc.driver.OracleDriver");
        
        // For Oracle XE or standard DB
        // Format: jdbc:oracle:thin:@host:port:SID
        // Example for Oracle XE on localhost with SID = XE
        ds.setUrl("jdbc:oracle:thin:@localhost:1521:XE");

        // Use your Oracle username and password here
        ds.setUsername("scott");
        ds.setPassword("tiger");

        return ds;
    }

    @Bean
    public JdbcTemplate jdbcTemplate(DataSource ds) {
        return new JdbcTemplate(ds);
    }
}
