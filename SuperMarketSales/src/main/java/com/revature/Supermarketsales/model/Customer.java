package com.revature.Supermarketsales.model;

public class Customer {
    private int customerId;
    private String customerType;
    private String gender;

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Customer{" +
               "customerId=" + customerId +
               ", customerType='" + customerType + '\'' +
               ", gender='" + gender + '\'' +
               '}';
    }
}
