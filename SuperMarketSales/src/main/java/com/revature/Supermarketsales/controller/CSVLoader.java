package com.revature.Supermarketsales.controller;

import com.opencsv.exceptions.CsvValidationException;
import com.revature.Supermarketsales.Util.DbConn;
import com.opencsv.CSVReader;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class CSVLoader {
    public static void main(String[] args) {
        String csvFile = "supermarket_sales - Sheet1.csv";

        try (Connection conn = DbConn.getConnection();
                InputStream input = CSVLoader.class.getClassLoader().getResourceAsStream(csvFile);
                CSVReader reader = new CSVReader(new InputStreamReader(input))
        ) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            if (input == null) {
                System.out.println(" CSV file not found in resources.");
                return;
            }
            String[] data;
            reader.readNext();

            while ((data = reader.readNext()) != null) {
                String invoiceId = data[0].trim();
                String branch = data[1].trim();
                String city = data[2].trim();
                String customerType = data[3].trim();
                String gender = data[4].trim();
                String productLine = data[5].trim();
                double unitPrice = Double.parseDouble(data[6].trim());
                int quantity = Integer.parseInt(data[7].trim());
                double tax = Double.parseDouble(data[8].trim());
                double total = Double.parseDouble(data[9].trim());
                LocalDate date = LocalDate.parse(data[10].trim(), DateTimeFormatter.ofPattern("M/d/yyyy"));
                LocalTime time = LocalTime.parse(data[11].trim());
                String payment = data[12].trim();
                double cogs = Double.parseDouble(data[13].trim());
                double margin = Double.parseDouble(data[14].trim());
                double income = Double.parseDouble(data[15].trim());
                double rating = Double.parseDouble(data[16].trim());

                PreparedStatement checkBranch = conn.prepareStatement("SELECT branch_id FROM branch WHERE branch_id = ?");
                checkBranch.setString(1, branch);
                ResultSet rsBranch = checkBranch.executeQuery();
                if (!rsBranch.next()) {
                    PreparedStatement insertBranch = conn.prepareStatement("INSERT INTO branch (branch_id, city) VALUES (?, ?)");
                    insertBranch.setString(1, branch);
                    insertBranch.setString(2, city);
                    insertBranch.executeUpdate();
                }

                int productId;
                PreparedStatement checkProduct = conn.prepareStatement("SELECT product_id FROM products WHERE product_line = ? AND unit_price = ?");
                checkProduct.setString(1, productLine);
                checkProduct.setDouble(2, unitPrice);
                ResultSet rsProduct = checkProduct.executeQuery();
                if (rsProduct.next()) {
                    productId = rsProduct.getInt("product_id");
                } else {
                    PreparedStatement insertProduct = conn.prepareStatement("INSERT INTO products (product_line, unit_price) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS);
                    insertProduct.setString(1, productLine);
                    insertProduct.setDouble(2, unitPrice);
                    insertProduct.executeUpdate();
                    ResultSet keys = insertProduct.getGeneratedKeys();
                    keys.next();
                    productId = keys.getInt(1);
                }

                int customerId;
                PreparedStatement checkCustomer = conn.prepareStatement("select customer_id from customers where customer_type = ? and gender = ?");
                checkCustomer.setString(1, customerType);
                checkCustomer.setString(2, gender);
                ResultSet rsCustomer = checkCustomer.executeQuery();
                if (rsCustomer.next()) {
                    customerId = rsCustomer.getInt("customer_id");
                } else {
                    PreparedStatement insertCustomer = conn.prepareStatement("insert into customers (customer_type, gender) values (?, ?)", Statement.RETURN_GENERATED_KEYS);
                    insertCustomer.setString(1, customerType);
                    insertCustomer.setString(2, gender);
                    insertCustomer.executeUpdate();
                    ResultSet keys = insertCustomer.getGeneratedKeys();
                    keys.next();
                    customerId = keys.getInt(1);
                }

                PreparedStatement insertSale = conn.prepareStatement(
                        "insert into sales_transactions (invoice_id, branch_id, product_id, customer_id, quantity, tax, total,transaction_date, transaction_time, payment_method, cogs, gross_margin_pct, gross_income, rating) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
                );
                insertSale.setString(1, invoiceId);
                insertSale.setString(2, branch);
                insertSale.setInt(3, productId);
                insertSale.setInt(4, customerId);
                insertSale.setInt(5, quantity);
                insertSale.setDouble(6, tax);
                insertSale.setDouble(7, total);
                insertSale.setDate(8, Date.valueOf(date));
                insertSale.setTime(9, Time.valueOf(time));
                insertSale.setString(10, payment);
                insertSale.setDouble(11, cogs);
                insertSale.setDouble(12, margin);
                insertSale.setDouble(13, income);
                insertSale.setDouble(14, rating);
                insertSale.executeUpdate();
            }

            System.out.println(" Data inserted successfully using DBUtil and OpenCSV!");

        } catch (SQLException | IOException | ClassNotFoundException | CsvValidationException e) {
            throw new RuntimeException(e);
        }
    }
}
