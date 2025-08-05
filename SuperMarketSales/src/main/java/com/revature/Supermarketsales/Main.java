package com.revature.Supermarketsales;
import com.revature.Supermarketsales.Service.*;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        KPIsService service = new KPIsService();
        SalesAnalysisService salesService = new SalesAnalysisService();
        SalesComparision comparisonService = new SalesComparision();
        Customer customerService = new Customer();
        PeakSales peakService = new PeakSales();
        Profitability profitability = new Profitability();
        DiscountImpact discountImpact = new DiscountImpact();

        int choice;

        do {
            System.out.println(" Supermarket Sales Analysis");
            System.out.println("1. View KPIs (Total Sales, Gross Income, Avg Rating)");
            System.out.println("2. Analyze sales trends over time (daily, weekly, monthly, quarterly, yearly)");
            System.out.println("3. Compare Sales Performance (Product Line, Branch, City)");
            System.out.println("4. Analyze Customer Purchasing Patterns");
            System.out.println("5. Profitability of products");
            System.out.println("6. Impact of discounts");
            System.out.println("7. Peak Sales ");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    int kpiChoice;
                    do{
                        System.out.println("KPI menu:");
                        System.out.println("1.View Total Sales");
                        System.out.println("2.View Total Gross Income");
                        System.out.println("3.View Average rating");
                        System.out.println("4.Back to main");
                        System.out.println("Enter Your Choice: ");
                        kpiChoice=sc.nextInt();
                        switch (kpiChoice) {
                            case 1:
                                service.displayTotalSales();
                                break;
                            case 2:
                                service.displayTotalGrossIncome();
                                break;
                            case 3:
                                service.displayAverageRating();
                                break;
                            case 4:
                                System.out.println(" Returning to main menu...");
                                break;
                            default:
                                System.out.println(" Invalid KPI option. Try again.");
                        }
                    } while (kpiChoice != 4);
                    break;
                case 2:
                    int trendChoice;
                    do {
                        System.out.println("Sales Trend Analysis Menu:");
                        System.out.println("1. Daily Trend");
                        System.out.println("2. Weekly Trend");
                        System.out.println("3. Monthly Trend");
                        System.out.println("4. Quarterly Trend");
                        System.out.println("5. Yearly Trend");
                        System.out.println("6. Back to main");
                        System.out.print("Enter your choice: ");
                        trendChoice = sc.nextInt();

                        switch (trendChoice) {
                            case 1:
                                salesService.getDailyTrend();
                                break;
                            case 2:
                                salesService.getWeeklyTrend();
                                break;
                            case 3:
                                salesService.getMonthlyTrend();
                                break;
                            case 4:
                                salesService.getQuarterlyTrend();
                                break;
                            case 5:
                                salesService.getYearlyTrend();
                                break;
                            case 6:
                                System.out.println(" Returning to Sales Analysis Menu");
                                break;
                            default:
                                System.out.println("Invalid option. Try again.");
                        }
                    } while (trendChoice != 6);
                    break;
                case 3:
                    int compareChoice;
                    do{
                        System.out.println(" Sales Comparison Menu:");
                        System.out.println("1. Compare by Product Line");
                        System.out.println("2. Compare by Branch");
                        System.out.println("3. Compare by City");
                        System.out.println("4. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        compareChoice = sc.nextInt();

                        switch (compareChoice) {
                            case 1:
                                comparisonService.byProductLine();
                                break;
                            case 2:
                                comparisonService.byBranch();
                                break;
                            case 3:
                                comparisonService.byCity();
                                break;
                            case 4:
                                System.out.println(" Returning to main menu");
                                break;
                            default:
                                System.out.println(" Invalid comparison option.");
                        }
                    } while (compareChoice != 4);
                    break;
                case 4:
                    int custChoice;
                    do {
                        System.out.println(" Customer Pattern Analysis Menu:");
                        System.out.println("1. By Customer Type");
                        System.out.println("2. By Gender");
                        System.out.println("3. By Payment Method");
                        System.out.println("4. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        custChoice = sc.nextInt();

                        switch (custChoice) {
                            case 1:
                                customerService.byCustomerType();
                                break;
                            case 2:
                                customerService.byGender();
                                break;
                            case 3:
                                customerService.byPaymentMethod();
                                break;
                            case 4:
                                System.out.println("Returning to Main Menu");
                                break;
                            default:
                                System.out.println("Invalid choice.");
                        }
                    } while (custChoice != 4);
                    break;
                case 5:
                    profitability.displayCategoryProfitability();
                    break;
                case 6:
                    discountImpact.evaluateImpact();
                    break;
                case 7:
                    int peakChoice;
                    do {
                        System.out.println("Peak Sales Menu:");
                        System.out.println("1. View Peak Sales Hours");
                        System.out.println("2. View Peak Sales Days");
                        System.out.println("3. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        peakChoice = sc.nextInt();

                        switch (peakChoice) {
                            case 1:
                                peakService.showPeakHours();
                                break;
                            case 2:
                                peakService.showPeakDays();
                                break;
                            case 3:
                                System.out.println("Returning to Main Menu");
                                break;
                            default:
                                System.out.println("Invalid option. Try again.");
                        }
                    } while (peakChoice != 3);
                    break;
                case 8:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 8);
    }
}
