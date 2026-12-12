import java.util.Scanner;

class FoodItem {
    int itemId;
    String itemName;
    double price;

    FoodItem(int id, String name, double price) {
        this.itemId = id;
        this.itemName = name;
        this.price = price;
    }
}

class Customer {
    int customerId;
    String customerName;

    static int idCounter = 1001;

    Customer(String name) {
        this.customerId = idCounter++;
        this.customerName = name;
    }
}

public class RestaurantSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        FoodItem[] menu = new FoodItem[7];

        menu[0] = new FoodItem(1, "Idli", 30);
        menu[1] = new FoodItem(2, "Masala Dosa", 60);
        menu[2] = new FoodItem(3, "Plain Dosa", 40);
        menu[3] = new FoodItem(4, "Vada", 20);
        menu[4] = new FoodItem(5, "Pongal", 50);
        menu[5] = new FoodItem(6, "Poori", 45);
        menu[6] = new FoodItem(7, "Uttapam", 55);

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        Customer c = new Customer(name);

        System.out.println("\n===== CUSTOMER DETAILS =====");
        System.out.println("Customer ID: " + c.customerId);
        System.out.println("Customer Name: " + c.customerName);

        System.out.println("\n===== SOUTH INDIAN FOOD MENU =====");

        for (int i = 0; i < menu.length; i++) {
            System.out.println(menu[i].itemId + ". "
                    + menu[i].itemName + " - Rs. "
                    + menu[i].price);
        }

        double grandTotal = 0;
        int choice;

        do {
            System.out.print("\nEnter Food ID (0 to Finish): ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 7) {

                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();

                if (qty > 0) {
                    double amount = menu[choice - 1].price * qty;

                    grandTotal += amount;

                    System.out.println("Food: "
                            + menu[choice - 1].itemName);
                    System.out.println("Amount: Rs. " + amount);
                } else {
                    System.out.println("Invalid Quantity!");
                }

            } else if (choice != 0) {
                System.out.println("Invalid Food ID!");
            }

        } while (choice != 0);

        System.out.println("\n===== FINAL BILL =====");
        System.out.println("Customer ID: " + c.customerId);
        System.out.println("Customer Name: " + c.customerName);
        System.out.println("--------------------------");
        System.out.println("Grand Total: Rs. " + grandTotal);
        System.out.println("--------------------------");
        System.out.println("Thank You! Visit Again.");

        sc.close();
    }
}