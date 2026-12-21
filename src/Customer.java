package restaurant;

public class Customer {
    private static int totalCustomers = 0;

    private String name;
    private String phone;
    private int loyaltyPoints;
    private boolean vip;

    public Customer() {
        this.name = "Guest";
        this.phone = "not provided";
        this.loyaltyPoints = 0;
        this.vip = false;
        totalCustomers++;
    }

    public Customer(String name, String phone, int loyaltyPoints, boolean vip) {
        this();
        this.setName(name);
        this.setLoyaltyPoints(loyaltyPoints);
        this.phone = phone;
        this.vip = vip;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("  [Validation] Customer name cannot be empty. Old value kept: " + this.name);
        } else {
            this.name = name;
        }
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getLoyaltyPoints() {
        return this.loyaltyPoints;
    }

    public void setLoyaltyPoints(int loyaltyPoints) {
        if (loyaltyPoints < 0) {
            System.out.println("  [Validation] Points cannot be negative. Old value kept: " + this.loyaltyPoints);
        } else {
            this.loyaltyPoints = loyaltyPoints;
        }
    }

    public boolean isVip() {
        return this.vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    public int getDiscountPercent() {
        if (this.vip) {
            return 15;
        } else if (this.loyaltyPoints >= 100) {
            return 10;
        } else if (this.loyaltyPoints >= 50) {
            return 5;
        }
        return 0;
    }

    public void earnPoints(double amountPaid) {
        if (amountPaid <= 0) {
            return;
        }
        this.loyaltyPoints += (int) (amountPaid / 1000);
        if (this.loyaltyPoints >= 200) {
            this.vip = true;
        }
    }

    public String getInfo() {
        String status = this.vip ? "VIP" : "regular";
        return this.name + " | phone: " + this.phone + " | points: " + this.loyaltyPoints
                + " | " + status + " | discount: " + this.getDiscountPercent() + "%";
    }

    public static int getTotalCustomers() {
        return totalCustomers;
    }
}
