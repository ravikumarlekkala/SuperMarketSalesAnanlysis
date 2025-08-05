package com.revature.Supermarketsales.Service;

import com.revature.Supermarketsales.DAO.SalesAnalysisDAOImpl;
import com.revature.Supermarketsales.Util.DbConn;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SalesAnalysisService {
    private static final Logger logger = LoggerFactory.getLogger(SalesAnalysisService.class);
    private final SalesAnalysisDAOImpl dao;

    public SalesAnalysisService() {

        this.dao = new SalesAnalysisDAOImpl();
    }

    public void getDailyTrend() throws SQLException {
        logger.info(" Daily Sales Trend:");
        dao.getDailyTrend();
    }

    public void getWeeklyTrend() throws SQLException {
        logger.info(" Weekly Sales Trend:");
        dao.getWeeklyTrend();
    }

    public void getMonthlyTrend() throws SQLException {
        logger.info(" Monthly Sales Trend:");
        dao.getMonthlyTrend();
    }

    public void getQuarterlyTrend() throws SQLException {
        logger.info(" Quarterly Sales Trend:");
        dao.getQuarterlyTrend();

    }

    public void getYearlyTrend() throws SQLException {
         dao.getYearlyTrend();
    }
}
