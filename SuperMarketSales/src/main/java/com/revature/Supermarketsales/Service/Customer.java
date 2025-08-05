package com.revature.Supermarketsales.Service;

import com.revature.Supermarketsales.DAO.CustomerDAOImpl;
import com.revature.Supermarketsales.DAO.CustomerDAOInterface;
import org.slf4j.LoggerFactory;

import java.sql.SQLException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class Customer {
    private static final Logger logger = LoggerFactory.getLogger(Customer.class);
    private final CustomerDAOInterface dao;

    public Customer() {
        this.dao = new CustomerDAOImpl();
    }

    public void byCustomerType() throws SQLException {
        logger.info("Analysing by customer type");
        dao.byCustomerType();
    }

    public void byGender() throws SQLException {
        logger.info("Analysing by gender");
        dao.byGender();
    }

    public void byPaymentMethod() throws SQLException {
        logger.info("Analysing by payment method");
        dao.byPaymentMethod();
    }
}
