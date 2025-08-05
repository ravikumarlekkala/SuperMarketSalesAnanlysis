package com.revature.Supermarketsales.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface SalesAnalysisDAOInterface {
    void getDailyTrend();
    void getWeeklyTrend();
    void getMonthlyTrend();
    void getQuarterlyTrend();
    void getYearlyTrend();
}
