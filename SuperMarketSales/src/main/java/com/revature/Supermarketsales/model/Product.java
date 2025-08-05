package com.revature.Supermarketsales.model;

public class Product {
    private int productId;
    private String productLine;
    private double UnitPrice;

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductLine() {
        return productLine;
    }

    public void setProductLine(String productLine) {
        this.productLine = productLine;
    }

    public double getUnitPrice() {
        return UnitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        UnitPrice = unitPrice;
    }

    @Override
    public String toString() {
        return "Product{" +
               "productId=" + productId +
               ", productLine='" + productLine + '\'' +
               ", UnitPrice=" + UnitPrice +
               '}';
    }
}
