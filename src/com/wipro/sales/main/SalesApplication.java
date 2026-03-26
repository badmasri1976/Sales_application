package com.wipro.sales.main;

import com.wipro.sales.bean.*;
import com.wipro.sales.service.Administrator;

import java.text.SimpleDateFormat;
import java.util.*;

public class SalesApplication {
     static Scanner sc = new Scanner(System.in);
     static Administrator admin = new Administrator();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Insert Stock");
            System.out.println("2. Delete Stock");
            System.out.println("3. Insert Sales");
            System.out.println("4. View Sales Report");
            System.out.println("5. Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1: insertStockUI(); break;
                case 2: deleteStockUI(); break;
                case 3: insertSalesUI(); break;
                case 4: viewReportUI(); break;
                case 5: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

     static void insertStockUI() {
        sc.nextLine();
        Product p = new Product();
        System.out.print("Product Name: "); p.setProductName(sc.nextLine());
        System.out.print("Quantity On Hand: "); p.setQuantityOnHand(sc.nextInt());
        System.out.print("Unit Price: "); p.setProductUnitPrice(sc.nextDouble());
        System.out.print("Reorder Level: "); p.setReorderLevel(sc.nextInt());
        String result = admin.insertStock(p);
        System.out.println("Result: " + result);
    }

     static void deleteStockUI() {
        sc.nextLine();
        System.out.print("Enter Product ID: ");
        String id = sc.nextLine();
        String result = admin.deleteStock(id);
        System.out.println("Result: " + result);
    }

     static void insertSalesUI() {
        sc.nextLine();
        Sales s = new Sales();
        System.out.print("Product ID: "); s.setProductID(sc.nextLine());
        System.out.print("Quantity Sold: "); s.setQuantitySold(sc.nextInt());
        System.out.print("Sales Price per Unit: "); s.setSalesPricePerUnit(sc.nextDouble());
        s.setSalesDate(new Date());
        String result = admin.insertSales(s);
        System.out.println("Result: " + result);
    }

     static void viewReportUI() {
        ArrayList<SalesReport> list = admin.getSalesReport();
        System.out.println("\n---- SALES REPORT ----");
        System.out.printf("%-8s %-10s %-8s %-15s %-6s %-10s %-10s %-10s%n",
                "SalesID","Date","ProdID","ProdName","Qty","Cost","SalePrice","Profit");
        SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy");
        for (SalesReport r : list) {
            System.out.printf("%-8s %-10s %-8s %-15s %-6d %-10.2f %-10.2f %-10.2f%n",
                    r.getSalesID(), df.format(r.getSalesDate()), r.getProductID(), r.getProductName(),
                    r.getQuantitySold(), r.getProductUnitPrice(),
                    r.getSalesPricePerUnit(), r.getProfitAmount());
        }
    }
}
