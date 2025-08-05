package com.revature.Supermarketsales.Service;

import com.revature.Supermarketsales.DAO.ImpactOfDiscountsDAOImpl;
import com.revature.Supermarketsales.DAO.ImpactOfDiscountsDAOInterface;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.sql.SQLException;

public class DiscountImpact {
    private static final Logger logger = LoggerFactory.getLogger(DiscountImpact.class);
    private final ImpactOfDiscountsDAOInterface dao = new ImpactOfDiscountsDAOImpl();

    public void evaluateImpact() throws SQLException {
        dao.evaluateDiscountImpact();
    }

}
