package com.revature.Supermarketsales.Service;

import com.revature.Supermarketsales.DAO.KPIsDAOImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KPIsService {
    private static final Logger logger = LoggerFactory.getLogger(KPIsService.class);
    private final KPIsDAOImpl salesDAO;

    public KPIsService() {
        this.salesDAO = new KPIsDAOImpl();
    }

    public void displayTotalSales() {
        logger.info("Displaying Total Sales");
        salesDAO.gettotalSales();
    }

    public void displayTotalGrossIncome() {
        logger.info("Displaying Gross Income");
        salesDAO.getTotalGrossIncome();
    }

    public void displayAverageRating() {
        logger.info("Displaying Rating");
        salesDAO.getAverageRating();
    }
}

