package com.revature.Supermarketsales.DAO;

import com.revature.Supermarketsales.Util.DbConn;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.sql.*;

public class CustomerDAOImpl implements CustomerDAOInterface{
    private static final Logger logger = LoggerFactory.getLogger(CustomerDAOImpl.class);
    Connection conn = DbConn.getConnection();
    @Override
    public void byCustomerType() {
        String sql = "select c.customer_type, sum(s.total) as total_spent from customers c join sales_transactions s on c.customer_id = s.customer_id group by c.customer_type order by c.customer_type";

        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            logger.info(" Customer Spending by Customer Type:");
            while (rs.next()) {
                String type = rs.getString("customer_type");
                BigDecimal total = rs.getBigDecimal("total_spent");
                System.out.println( type + ": " + total);
            }
        } catch (SQLException e) {
            logger.error("Error occurred while analyzing spending by customer type.", e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public void byGender() {
        String sql = "select c.gender, sum(s.total) as total_spent from customers c join sales_transactions s on c.customer_id = s.customer_id group by c.gender order by c.gender";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            logger.info(" Customer Spending by Gender:");
            while (rs.next()) {
                String gender = rs.getString("gender");
                BigDecimal total = rs.getBigDecimal("total_spent");
                System.out.println( gender + ": " + total);
            }
        } catch (SQLException e) {
            logger.error("Error occurred while analyzing spending by gender.", e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public void byPaymentMethod() {
        String sql = "select payment_method, sum(total) as total_spent from sales_transactions group by payment_method order by payment_method";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            logger.info(" Customer Spending by Payment Method:");
            while (rs.next()) {
                String method = rs.getString("payment_method");
                BigDecimal total = rs.getBigDecimal("total_spent");
                System.out.println( method + ": " + total);
            }
        } catch (SQLException e) {
            logger.error("Error occurred while analyzing spending by payment.", e);
            throw new RuntimeException(e);
        }
    }
}
