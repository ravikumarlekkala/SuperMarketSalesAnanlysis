package com.revature.Supermarketsales.model;

import java.sql.Date;
import java.sql.Time;

public class Sales {
    private String invoiceId;
    private String branchId;
    private int productId;
    private int customerId;
    private int quantity;
    private double tax;
    private double total;
    private Date transactionDate;
    private Time transactionTime;
    private String paymentMethod;
    private double cogs;
    private double grossMarginPer;
    private double grossIncome;
    private double rating;

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }

    public Time getTransactionTime() {
        return transactionTime;
    }

    public void setTransactionTime(Time transactionTime) {
        this.transactionTime = transactionTime;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getCogs() {
        return cogs;
    }

    public void setCogs(double cogs) {
        this.cogs = cogs;
    }

    public double getGrossMarginPer() {
        return grossMarginPer;
    }

    public void setGrossMarginPer(double grossMarginPer) {
        this.grossMarginPer = grossMarginPer;
    }

    public double getGrossIncome() {
        return grossIncome;
    }

    public void setGrossIncome(double grossIncome) {
        this.grossIncome = grossIncome;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Sales{" +
               "invoiceId='" + invoiceId + '\'' +
               ", branchId='" + branchId + '\'' +
               ", productId=" + productId +
               ", customerId=" + customerId +
               ", quantity=" + quantity +
               ", tax=" + tax +
               ", total=" + total +
               ", transactionDate=" + transactionDate +
               ", transactionTime=" + transactionTime +
               ", paymentMethod='" + paymentMethod + '\'' +
               ", cogs=" + cogs +
               ", grossMarginPer=" + grossMarginPer +
               ", grossIncome=" + grossIncome +
               ", rating=" + rating +
               '}';
    }
}
