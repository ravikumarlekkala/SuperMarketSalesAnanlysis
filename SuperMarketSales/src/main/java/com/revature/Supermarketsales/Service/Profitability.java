package com.revature.Supermarketsales.Service;

import com.revature.Supermarketsales.DAO.ProfitabilityDAOImpl;
import com.revature.Supermarketsales.DAO.ProfitabilityDAOInterface;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Profitability {
    private static final Logger logger = LoggerFactory.getLogger(Profitability.class);
    private final ProfitabilityDAOInterface dao = new ProfitabilityDAOImpl();
    public void displayCategoryProfitability(){
            dao.getProfitabilityByCategory();
    }
}
