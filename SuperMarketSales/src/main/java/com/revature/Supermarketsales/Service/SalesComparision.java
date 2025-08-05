package com.revature.Supermarketsales.Service;

import com.revature.Supermarketsales.DAO.SalesComparisionDAOImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.SQLException;

public class SalesComparision {
    private static final Logger logger = LoggerFactory.getLogger(SalesComparision.class);
    private final SalesComparisionDAOImpl dao;

    public SalesComparision() {
        this.dao = new SalesComparisionDAOImpl();
    }

    public void byProductLine() throws SQLException {
        logger.info(" Sales by Product Line:");
        dao.byProductLine();
    }

    public void byBranch() throws SQLException {
        logger.info(" Sales by Branch:");
        dao.byBranch();
    }

    public void byCity() throws SQLException {
        logger.info(" Sales by City:");
        dao.byCity();
    }
}
