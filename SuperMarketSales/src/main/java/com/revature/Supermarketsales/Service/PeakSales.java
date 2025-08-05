package com.revature.Supermarketsales.Service;

import com.revature.Supermarketsales.DAO.PeakSalesDAOImpl;
import com.revature.Supermarketsales.DAO.PeakSalesDAOInterface;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PeakSales {
    private static final Logger logger = LoggerFactory.getLogger(PeakSales.class);
    private final PeakSalesDAOInterface dao = new PeakSalesDAOImpl();

    public void showPeakHours() throws SQLException {
        logger.info(" Top Peak Sales Hours:");
        dao.getPeakHours();
    }

    public void showPeakDays() throws SQLException {
        logger.info(" Top Peak Sales Days:");
        dao.getPeakDays();
    }
}
