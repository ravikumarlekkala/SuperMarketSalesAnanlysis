package com.revature.Supermarketsales.model;

public class Branch {
    private String branchId;
    private String City;

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String city) {
        City = city;
    }

    @Override
    public String toString() {
        return "Branch{" +
               "branchId='" + branchId + '\'' +
               ", City='" + City + '\'' +
               '}';
    }
}
