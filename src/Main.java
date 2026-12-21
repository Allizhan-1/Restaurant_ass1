package restaurant;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== RESTAURANT MANAGEMENT SYSTEM ===");

        printTitle("1. Creating objects with both constructors");

        MenuItem defaultDish = new MenuItem();
        MenuItem pizza = new MenuItem("Margherita Pizza", 3500, 10, true);
        MenuItem soup = new MenuItem("Tomato Soup", 1800, 2, true);
        MenuItem lemonade = new MenuItem("Lemonade", 900, 30, true);
        MenuItem steak = new MenuItem("Beef Steak", 7500, 5, true);

        Table table1 = new Table(1, 4, false, "window");
        Table table2 = new Table();

        Customer guest = new Customer();
        Customer vipCustomer = new Customer("Aigerim", "+7 701 111 22 33", 250, true);

        System.out.println("Default dish:  " + defaultDish.getInfo());
        System.out.println("Pizza:         " + pizza.getInfo());
        System.out.println("Table 1:       " + table1.getInfo());
        System.out.println("Default table: " + table2.getInfo());
        System.out.println("Default guest: " + guest.getInfo());
        System.out.println("VIP customer:  " + vipCustomer.getInfo());

        printTitle("2. Registering a customer from the keyboard (Scanner)");

        Customer customer = new Customer();
        System.out.print("Enter customer name: ");
        customer.setName(scanner.nextLine());
        System.out.print("Enter phone number: ");
        customer.setPhone(scanner.nextLine());
        System.out.print("Enter loyalty points (integer): ");
        customer.setLoyaltyPoints(scanner.nextInt());
        scanner.nextLine();
        System.out.println("Registered: " + customer.getInfo());

        printTitle("3. Getters and setters: state before and after");

        System.out.println("BEFORE: " + pizza.getInfo());
        pizza.setPrice(pizza.getPrice() + 300);
        pizza.setStock(15);
        System.out.println("AFTER:  " + pizza.getInfo());

        System.out.println("Validation demo (invalid values are rejected):");
        pizza.setPrice(-100);
        pizza.setName("");
        table1.setSeats(0);
        customer.setLoyaltyPoints(-5);

        printTitle("4. Non-static methods");

        System.out.println("Pizza with 10% discount: " + pizza.getPriceWithDiscount(10) + " KZT");
        System.out.println("Sell 2 soups: " + soup.sellPortions(2) + " -> " + soup.getInfo());
        System.out.println("Sell 1 more soup (sold out): " + soup.sellPortions(1));
        soup.restock(8);
        System.out.println("After restock: " + soup.getInfo());

        System.out.println("Can table 1 seat 5 guests? " + table1.canSeat(5));
        System.out.println("Can table 1 seat 3 guests? " + table1.canSeat(3));
        System.out.println("Occupy table 1 with 3 guests: " + table1.occupy(3) + " -> " + table1.getInfo());
        System.out.println("Occupy it again: " + table1.occupy(2));

        System.out.println("Discount of " + customer.getName() + ": " + customer.getDiscountPercent() + "%");
        System.out.println("Discount of " + vipCustomer.getName() + ": " + vipCustomer.getDiscountPercent() + "%");

        Order order = new Order(101, table1.getTableNumber(), 0, 0.0, false);
        System.out.println("Add 2 pizzas: " + order.addItem(pizza, 2));
        System.out.println("Add 1 soup:   " + order.addItem(soup, 1));
        System.out.println("Add 50 steaks (not enough): " + order.addItem(steak, 50));
        System.out.println(order.getInfo());

        int discount = vipCustomer.getDiscountPercent();
        double toPay = order.getAmountToPay(discount);
        System.out.println("Amount to pay for " + vipCustomer.getName() + " with " + discount + "% discount: " + toPay + " KZT");
        System.out.println("Pay the order: " + order.pay() + " -> " + order.getInfo());
        System.out.println("Pay it again:  " + order.pay());
        vipCustomer.earnPoints(toPay);
        System.out.println("After payment: " + vipCustomer.getInfo());
        table1.free();
        System.out.println("Table freed:   " + table1.getInfo());

        printTitle("5. Array of MenuItem objects processed in a loop");

        MenuItem[] menu = {pizza, soup, lemonade, steak};
        double stockValue = 0;
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i].getInfo());
            stockValue += menu[i].getPrice() * menu[i].getStock();
        }
        System.out.println("Value of all portions in stock: " + stockValue + " KZT");

        printTitle("6. Static fields via static methods (called through the class name)");

        System.out.println("MenuItem objects created: " + MenuItem.getTotalItemsCreated());
        System.out.println("Customer objects created: " + Customer.getTotalCustomers());
        System.out.println("Table objects created:    " + Table.getTotalTables());
        System.out.println("Order objects created:    " + Order.getTotalOrders());

        scanner.close();
    }

    private static void printTitle(String title) {
        System.out.println();
        System.out.println("--- " + title + " ---");
    }
}
