package com.revature.Supermarketsales.DAO;

import com.revature.Supermarketsales.Util.DbConn;

import java.sql.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PeakSalesDAOImpl implements PeakSalesDAOInterface {
    private static final Logger logger = LoggerFactory.getLogger(PeakSalesDAOImpl.class);
    Connection conn = DbConn.getConnection();
    @Override
    public void getPeakHours() {
        String sql = "select hour(transaction_time) as hour, sum(total) as total_sales from sales_transactions group by hour order by total_sales desc limit 5";
        logger.info("Peak sales hours");
        PreparedStatement stmt = null;
        ResultSet rs;
        try {
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            System.out.println("Hour" + "   " + "Total Sales");
            while (rs.next()) {
                int hour = rs.getInt("hour");
                double totalSales = rs.getDouble("total_sales");
                System.out.println( hour + "   " + "rs-" + totalSales);
            }
        } catch (SQLException e) {
            logger.error("Error getting peak hours:",e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public void getPeakDays(){
        String sql = "select DAYNAME(transaction_date) as day, sum(total) as total_sales from sales_transactions group by day order by total_sales desc limit 5";

        logger.info("Peak days sales");
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            System.out.println( "Day" + "   " + "Total Sales");
            while (rs.next()) {
                String day = rs.getString("day");
                double totalSales = rs.getDouble("total_sales");
                System.out.println( day + "    " + "rs-" + totalSales);
            }
        } catch (SQLException e) {
            logger.error("Error getting peak days:",e);
            throw new RuntimeException(e);
        }
    }
}
