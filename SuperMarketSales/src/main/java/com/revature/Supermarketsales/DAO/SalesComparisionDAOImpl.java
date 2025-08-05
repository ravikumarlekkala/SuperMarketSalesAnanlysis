package com.revature.Supermarketsales.DAO;

import com.revature.Supermarketsales.Util.DbConn;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.sql.*;

public class SalesComparisionDAOImpl implements SalesComparisonDAOInterface{
    private static final Logger logger = LoggerFactory.getLogger(SalesComparisionDAOImpl.class);
    Connection conn = DbConn.getConnection();
    @Override
    public void byProductLine() {
        String sql = "select p.product_line AS product, sum(s.total) as total from products p join sales_transactions s using(product_id) group by product order by product";
        logger.info("Comparision by product line");
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String product = rs.getString("product");
                BigDecimal total = rs.getBigDecimal("total");
                System.out.println("Product Line: " + product +"  " +  " Sales: rs-" + total);
            }
        } catch (SQLException e) {
            logger.error("Error during comparing by product line:{}",e.getMessage(),e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public void byBranch() {
        String sql = "select b.branch_id as branch, sum(s.total) as total from branch b join sales_transactions s on b.branch_id = s.branch_id group by branch order by branch";
        logger.info("Comparision by branch");
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String branch = rs.getString("branch");
                BigDecimal total = rs.getBigDecimal("total");
                System.out.println("Branch: " + branch + "      Sales: rs-" + total);
            }
        } catch (SQLException e) {
            logger.error("Error during comparing by branch:{}",e.getMessage(),e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public void byCity(){
        String sql = "select b.city as city, sum(s.total) as total from branch b join sales_transactions s on b.branch_id = s.branch_id group by city order by city";
        logger.info("Comparision by city");
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String city = rs.getString("city");
                BigDecimal total = rs.getBigDecimal("total");
                System.out.println("City: " + city + "     Sales: rs-" + total);
            }
        } catch (SQLException e) {
            logger.error("Error during comparing by city:{}",e.getMessage(),e);
            throw new RuntimeException(e);
        }
    }
}
