package com.revature.Supermarketsales.DAO;

import com.revature.Supermarketsales.Util.DbConn;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class KPIsDAOImpl implements KPIsDAOInterface {
    private static final Logger logger = LoggerFactory.getLogger(KPIsDAOImpl.class);
    Connection conn = DbConn.getConnection();
    public void gettotalSales() {
        String sql = "select sum(total) from sales_transactions";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                double total = rs.getDouble(1);
                logger.info("Total sales:");
                System.out.println(total);
            } else {
                logger.warn("No sales data found.");
            }
        } catch (SQLException e) {
            logger.error("Error fetching total sales:",e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public void getTotalGrossIncome() {

        String sql = "select sum(gross_income) from sales_transactions";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                double income = rs.getDouble(1);
                logger.info("Total gross income:");
                System.out.println(income);
            } else {
                logger.warn("No income data found");
            }
        } catch (SQLException e) {
            logger.error("Error fetching total gross income:", e);
            throw new RuntimeException(e);
        }

    }

    @Override
    public void getAverageRating() {
        String sql = "select p.product_line as product, round(avg(s.rating), 2) as avg_product_rating from products p join sales_transactions s on p.product_id = s.product_id group by product";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            logger.info("Average rating per product line");
            System.out.println("Product Line" + "   " + "Avg Product Rating");

            while (rs.next()) {
                String product = rs.getString("product");
                double rating = rs.getDouble("avg_product_rating");
                System.out.println( product + "   " + rating);
            }

        } catch (SQLException e) {
            logger.error("Error fetching average rating per product:", e);
            throw new RuntimeException(e);
        }
    }
}
