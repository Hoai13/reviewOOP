package reviewOOP;

import java.util.ArrayList;

public class Store {
	ArrayList<Product> products = new ArrayList<>();

    void addProduct(Product p) {
        products.add(p);
    }
    Product getProductByName(String name) {
        for (Product p : products) {
            if (p.name.equalsIgnoreCase(name.trim())) {
                return p;
            }
        }
        return null;
    }
    
    void showByPrice() {
        products.sort((a, b) -> Double.compare(a.price, b.price));
        for (Product p : products) {
            System.out.println(p.name + " - " + p.price + " - " + p.category + " - SL: " + p.quantity);
        }
    }

    void showByCategory(String category) {
        for (Product p : products) {
            if (p.category.equalsIgnoreCase(category.trim())) {
                System.out.println(p.name + " - " + p.price + " - " + p.category + " - SL: " + p.quantity);
            }
        }
    }
    
    double totalValueByCategory(String category) {
        double sum = 0;
        for(Product p : products) {
        	 if (p.category.equalsIgnoreCase(category.trim())) {
                sum += p.price * p.quantity;
            }
        }
        return sum;
    }

    double order(String name, int qty) {
        Product p = getProductByName(name);
        if (p != null && p.quantity >= qty) {
            p.quantity -= qty;
            return p.price * qty;
        }
        return 0; 
    }
}
