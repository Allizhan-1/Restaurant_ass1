package restaurant;

public class Order {
    private static int totalOrders = 0;

    private int orderId;
    private int tableNumber;
    private int itemsCount;
    private double totalPrice;
    private boolean paid;

    public Order() {
        this.orderId = 0;
        this.tableNumber = 0;
        this.itemsCount = 0;
        this.totalPrice = 0.0;
        this.paid = false;
        totalOrders++;
    }

    public Order(int orderId, int tableNumber, int itemsCount, double totalPrice, boolean paid) {
        this();
        this.setItemsCount(itemsCount);
        this.setTotalPrice(totalPrice);
        this.orderId = orderId;
        this.tableNumber = tableNumber;
        this.paid = paid;
    }

    public int getOrderId() {
        return this.orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getTableNumber() {
        return this.tableNumber;
    }

    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }

    public int getItemsCount() {
        return this.itemsCount;
    }

    public void setItemsCount(int itemsCount) {
        if (itemsCount < 0) {
            System.out.println("  [Validation] Items count cannot be negative. Old value kept: " + this.itemsCount);
        } else {
            this.itemsCount = itemsCount;
        }
    }

    public double getTotalPrice() {
        return this.totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        if (totalPrice < 0) {
            System.out.println("  [Validation] Total price cannot be negative. Old value kept: " + this.totalPrice);
        } else {
            this.totalPrice = totalPrice;
        }
    }

    public boolean isPaid() {
        return this.paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public boolean addItem(MenuItem item, int quantity) {
        if (this.paid) {
            return false;
        }
        if (!item.sellPortions(quantity)) {
            return false;
        }
        this.itemsCount += quantity;
        this.totalPrice += item.getPrice() * quantity;
        return true;
    }

    public double getAmountToPay(int discountPercent) {
        if (discountPercent <= 0) {
            return this.totalPrice;
        }
        return this.totalPrice * (100 - discountPercent) / 100.0;
    }

    public boolean pay() {
        if (this.paid || this.itemsCount == 0) {
            return false;
        }
        this.paid = true;
        return true;
    }

    public String getInfo() {
        String status = this.paid ? "paid" : "not paid";
        return "Order #" + this.orderId + " | table " + this.tableNumber + " | items: " + this.itemsCount
                + " | total: " + this.totalPrice + " KZT | " + status;
    }

    public static int getTotalOrders() {
        return totalOrders;
    }
}
