package com.revature.Supermarketsales.DAO;

import com.revature.Supermarketsales.Util.DbConn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ImpactOfDiscountsDAOImpl implements ImpactOfDiscountsDAOInterface{
    private static final Logger logger = LoggerFactory.getLogger(CustomerDAOImpl.class);
    Connection conn = DbConn.getConnection();
    @Override
    public void evaluateDiscountImpact() {
        String sql = "select invoice_id,cogs,tax,total,gross_income,(total - (cogs + tax)) as discount,round((gross_income/(cogs + tax)) * 100, 2) as profit_margin_pct from sales_transactions limit 20" ;

        logger.info("Discount impact on profit margins");
        System.out.println("Invoice" + "  " + "COGS" + "  " + "Tax" + "  " + "Total" + "  " + "Gross Income" + "  " + "Discount" + "  " + "Profit Margin (%)");
        PreparedStatement ps = null;
        try {
            ps = conn.prepareStatement(sql);
            ResultSet rs= ps.executeQuery();
            while (rs.next()) {
                System.out.printf("%-12s rs%-9.2f rs%-9.2f rs%-9.2f rs%-14.2f rs%-9.2f %-20.2f%n",
                        rs.getString("invoice_id"),
                        rs.getDouble("cogs"),
                        rs.getDouble("tax"),
                        rs.getDouble("total"),
                        rs.getDouble("gross_income"),
                        rs.getDouble("discount"),
                        rs.getDouble("profit_margin_pct"));
            }
        } catch (SQLException e) {
            logger.error("Error while evaluating discount impact", e);
            throw new RuntimeException(e);
        }
    }
}