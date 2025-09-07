package reviewOOP;

public class Product {
		String name;
	    double price;
	    String category;
	    int quantity;
	    
		public Product(String name, double price, String category, int quantity) {
			this.name = name;
			this.price = price;
			this.category = category;
			this.quantity = quantity;
		}

void update(double newPrice, String newCategory, String newName) {
    if(newPrice > 0) this.price = newPrice;
    if(newCategory != null) this.category = newCategory;
    if(newName != null) this.name = newName;
}

public void applyDiscount(double percent) {
    if (percent > 0 && percent <= 100) {
        this.price = this.price * (1 - percent / 100);
    }
}

public boolean reduceQuantity(int qty) {
    if (this.quantity >= qty) {
        this.quantity -= qty;
        return true;
    }
    return false;
}
}
