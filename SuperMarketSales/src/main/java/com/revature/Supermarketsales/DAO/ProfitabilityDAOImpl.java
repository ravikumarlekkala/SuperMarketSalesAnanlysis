package com.revature.Supermarketsales.DAO;

import com.revature.Supermarketsales.Util.DbConn;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProfitabilityDAOImpl implements ProfitabilityDAOInterface {
    private static final Logger logger = LoggerFactory.getLogger(PeakSalesDAOImpl.class);

    @Override
    public void getProfitabilityByCategory(){
        String sql = "select p.product_line as category,sum(s.total) as total_revenue,sum(s.gross_income) as total_profit,round(sum(s.gross_income) / sum(s.total) * 100, 2) as profit_margin_pct from products p join sales_transactions s using (product_id) group by category order by total_profit DESC";

        logger.info("Profitability by category");
        Connection conn = DbConn.getConnection();
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            System.out.println("Category" + "   " + "Revenue" + "   " + "Profit (rs)" + "   " + "Profit Margin ");
            while (rs.next()) {
                String category = rs.getString("category");
                double revenue = rs.getDouble("total_revenue");
                double profit = rs.getDouble("total_profit");
                double margin = rs.getDouble("profit_margin_pct");

                System.out.println(category + "    " + revenue + "   " + profit + "   " + margin);
            }
        } catch (SQLException e) {
            logger.error("Error getting profitability:",e);
            throw new RuntimeException(e);
        }
    }
}
