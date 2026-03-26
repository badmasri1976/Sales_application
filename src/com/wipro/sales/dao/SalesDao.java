package com.wipro.sales.dao;

import com.wipro.sales.bean.*;

import java.util.*;

public class SalesDao {
     static Sales[] sales = new Sales[100];
     static int count = 0;
     static int seq = 1000;

     StockDao stockDao = new StockDao();

    public int insertSales(Sales s) {
        if (count < sales.length) {
            sales[count++] = s;
            return 1;
        }
        return 0;
    }

    public String generateSalesID(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        int year = c.get(Calendar.YEAR) % 100;
        return String.format("%02d%04d", year, seq++);
    }

    public ArrayList<SalesReport> getSalesReport() {
        ArrayList<SalesReport> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            Sales s = sales[i];
            Product p = stockDao.getStock(s.getProductID());
            if (p != null) {
                SalesReport r = new SalesReport();
                r.setSalesID(s.getSalesID());
                r.setSalesDate(s.getSalesDate());
                r.setProductID(s.getProductID());
                r.setProductName(p.getProductName());
                r.setQuantitySold(s.getQuantitySold());
                r.setProductUnitPrice(p.getProductUnitPrice());
                r.setSalesPricePerUnit(s.getSalesPricePerUnit());
                r.setProfitAmount((s.getSalesPricePerUnit() - p.getProductUnitPrice()) * s.getQuantitySold());
                list.add(r);
            }
        }
        return list;
    }
}

