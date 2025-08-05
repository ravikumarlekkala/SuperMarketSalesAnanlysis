package com.revature.Supermarketsales.DAO;

import com.revature.Supermarketsales.Util.DbConn;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;

public class SalesAnalysisDAOImpl implements SalesAnalysisDAOInterface {
    private static final Logger logger = LoggerFactory.getLogger(SalesAnalysisDAOImpl.class);

    Connection conn = DbConn.getConnection();

    public void getDailyTrend() {
        String sql = "select transaction_date, sum(total) as total_sales from sales_transactions GROUP BY transaction_date order by transaction_date";
        logger.info("Daily trends");
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            System.out.println("Date" + "   " + "Total Sales");
            while (rs.next()) {
                Date date = rs.getDate("transaction_date");
                double total = rs.getDouble("total_sales");
                System.out.println(date.toString() + "-->" + total);
            }
        } catch (SQLException e) {
            logger.error("Failed getting daily trend:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }

    }

    public void getWeeklyTrend() {
        String sql = "SELECT YEAR(transaction_date) AS year, WEEK(transaction_date, 1) AS week, SUM(total) AS total_sales FROM sales_transactions GROUP BY YEAR(transaction_date), WEEK(transaction_date, 1) ORDER BY year, week";
        logger.info("Weekly trends");
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            System.out.println("Year" + "   " + "Week" + "   " + "Total Sales ");
            while (rs.next()) {
                int year = rs.getInt("year");
                int week = rs.getInt("week");
                double total = rs.getDouble("total_sales");
                System.out.printf("%-8d %-6s ₹%.2f%n", year, week, total);
            }
        } catch (SQLException e) {
            logger.error("Failed getting Weekly trend:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }

    }

    public void getMonthlyTrend() {
        String sql = "SELECT YEAR(transaction_date) AS year, MONTH(transaction_date) AS month, SUM(total) AS total_sales FROM sales_transactions GROUP BY YEAR(transaction_date), MONTH(transaction_date) ORDER BY year, month";
        logger.info("Monthly trends");
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            System.out.println("Year" + "  " + "Month" + "   " + "Total Sales ");
            while (rs.next()) {
                int year = rs.getInt("year");
                int month = rs.getInt("month");
                double total = rs.getDouble("total_sales");
                System.out.printf("%-8d %-8d ₹%.2f%n", year, month, total);
            }
        } catch (SQLException e) {
            logger.error("Failed getting Monthly trend:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    public void getQuarterlyTrend() {
        String sql = "SELECT YEAR(transaction_date) AS year, QUARTER(transaction_date) AS quarter, SUM(total) AS total_sales FROM sales_transactions GROUP BY YEAR(transaction_date), QUARTER(transaction_date) ORDER BY year, quarter";
        logger.info("Quarterly trends");
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            System.out.println("Year" + "   " + "Quarter" + "  " + "Total Sales ");
            while (rs.next()) {
                int year = rs.getInt("year");
                int quarter = rs.getInt("quarter");
                double total = rs.getDouble("total_sales");
                System.out.printf("%-8d Q%-9d ₹%.2f%n", year, quarter, total);
            }
        } catch (SQLException e) {
            logger.error("Failed getting Quarterly trend:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    public void getYearlyTrend() {
        String sql = "SELECT YEAR(transaction_date) AS year, SUM(total) AS total_sales FROM sales_transactions GROUP BY YEAR(transaction_date) ORDER BY year";
        logger.info("Yearly trends");
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            System.out.println("Year" + "   " + "Total Sales ");
            while (rs.next()) {
                int year = rs.getInt("year");
                double total = rs.getDouble("total_sales");
                System.out.printf("%-8d ₹%.2f%n", year, total);
            }
        } catch (SQLException e) {
            logger.error("Failed getting Yearly trend:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }
}
