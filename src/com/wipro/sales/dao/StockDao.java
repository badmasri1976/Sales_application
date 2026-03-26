package com.wipro.sales.dao;

import com.wipro.sales.bean.Product;

public class StockDao {
     static Product[] products = new Product[100];
     static int count = 0;
     static int seq = 1000;

    public int insertStock(Product p) {
        if (count < products.length) {
            products[count++] = p;
            return 1;
        }
        return 0;
    }

    public String generateProductID(String productName) {
        String prefix = productName.substring(0, 2).toUpperCase();
        return prefix + (seq++);
    }

    public int updateStock(String productID, int soldQty) {
        for (int i = 0; i < count; i++) {
            if (products[i].getProductID().equals(productID)) {
                if (products[i].getQuantityOnHand() >= soldQty) {
                    products[i].setQuantityOnHand(products[i].getQuantityOnHand() - soldQty);
                    return 1;
                }
            }
        }
        return 0;
    }

    public Product getStock(String productID) {
        for (int i = 0; i < count; i++) {
            if (products[i].getProductID().equals(productID)) {
                return products[i];
            }
        }
        return null;
    }

    public int deleteStock(String productID) {
        for (int i = 0; i < count; i++) {
            if (products[i].getProductID().equals(productID)) {
                for (int j = i; j < count - 1; j++) {
                    products[j] = products[j + 1];
                }
                products[--count] = null;
                return 1;
            }
        }
        return 0;
    }

    public Product[] getAllProducts() {
        Product[] result = new Product[count];
        System.arraycopy(products, 0, result, 0, count);
        return result;
    }
}
