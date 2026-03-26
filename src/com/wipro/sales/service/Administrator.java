package com.wipro.sales.service;

import com.wipro.sales.bean.*;
import com.wipro.sales.dao.*;

import java.util.*;

public class Administrator {
     StockDao stockDao = new StockDao();
     SalesDao salesDao = new SalesDao();

    public String insertStock(Product stockObj) {
        if (stockObj == null || stockObj.getProductName() == null || stockObj.getProductName().length() < 2) {
            return "Data not Valid for insertion";
        }
        String id = stockDao.generateProductID(stockObj.getProductName());
        stockObj.setProductID(id);
        int res = stockDao.insertStock(stockObj);
        return res == 1 ? id : "Error";
    }

    public String deleteStock(String productID) {
        int res = stockDao.deleteStock(productID);
        return res == 1 ? "deleted" : "record cannot be deleted";
    }

    public String insertSales(Sales salesObj) {
        if (salesObj == null) return "Object not valid for insertion";
        Product p = stockDao.getStock(salesObj.getProductID());
        if (p == null) return "Unknown Product for sales";
        if (p.getQuantityOnHand() < salesObj.getQuantitySold()) return "Not enough stock on hand for sales";
        if (salesObj.getSalesDate().after(new Date())) return "Invalid date";

        String sid = salesDao.generateSalesID(salesObj.getSalesDate());
        salesObj.setSalesID(sid);
        int res1 = salesDao.insertSales(salesObj);
        int res2 = stockDao.updateStock(salesObj.getProductID(), salesObj.getQuantitySold());
        return (res1 == 1 && res2 == 1) ? "Sales Completed" : "Error";
    }

    public ArrayList<SalesReport> getSalesReport() {
        return salesDao.getSalesReport();
    }
}

