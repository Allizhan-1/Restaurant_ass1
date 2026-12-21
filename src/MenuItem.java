package restaurant;

public class MenuItem {
    private static int totalItemsCreated = 0;

    private String name;
    private double price;
    private int stock;
    private boolean available;

    public MenuItem() {
        this.name = "Unnamed dish";
        this.price = 0.0;
        this.stock = 0;
        this.available = false;
        totalItemsCreated++;
    }

    public MenuItem(String name, double price, int stock, boolean available) {
        this();
        this.setName(name);
        this.setPrice(price);
        this.setStock(stock);
        this.available = available;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("  [Validation] Name cannot be empty. Old value kept: " + this.name);
        } else {
            this.name = name;
        }
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            System.out.println("  [Validation] Price cannot be negative. Old value kept: " + this.price);
        } else {
            this.price = price;
        }
    }

    public int getStock() {
        return this.stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            System.out.println("  [Validation] Stock cannot be negative. Old value kept: " + this.stock);
        } else {
            this.stock = stock;
        }
    }

    public boolean isAvailable() {
        return this.available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double getPriceWithDiscount(int discountPercent) {
        if (discountPercent <= 0) {
            return this.price;
        }
        return this.price * (100 - discountPercent) / 100.0;
    }

    public boolean sellPortions(int quantity) {
        if (!this.available || quantity <= 0 || quantity > this.stock) {
            return false;
        }
        this.stock -= quantity;
        if (this.stock == 0) {
            this.available = false;
        }
        return true;
    }

    public void restock(int quantity) {
        if (quantity > 0) {
            this.stock += quantity;
            this.available = true;
        }
    }

    public String getInfo() {
        String status = this.available ? "available" : "NOT available";
        return this.name + " | " + this.price + " KZT | stock: " + this.stock + " | " + status;
    }

    public static int getTotalItemsCreated() {
        return totalItemsCreated;
    }
}
