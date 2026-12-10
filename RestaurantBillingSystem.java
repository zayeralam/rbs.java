import java.util.Scanner;

class FoodItem {
    int itemId;
    String itemName;
    double price;

    static int idCounter = 1;

    public FoodItem(String itemName, double price) {
        this.itemId = idCounter++;
        this.itemName = itemName;
        this.price = price;
    }
}

class Order {
    int orderId;
    FoodItem fooditem;
    int quantity;
    int tableNumber;
    double totalPrice;

    static int idCounter = 101;

    public Order(FoodItem fooditem, int quantity, int tableNumber) {
        this.orderId = idCounter++;
        this.fooditem = fooditem;
        this.quantity = quantity;
        this.tableNumber = tableNumber;
        this.totalPrice = quantity * fooditem.price;
    }
}

public class RestaurantSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        FoodItem[] foodItems = new FoodItem[10];
        Order[] orders = new Order[20];

        int menuCount = 0;
        int orderCount = 0;
        int choice;

        do {
            System.out.println("\n===== Restaurant Billing System =====");
            System.out.println("1. Add Food Item");
            System.out.println("2. View Menu");
            System.out.println("3. Place Order");
            System.out.println("4. View Orders");
            System.out.println("5. Generate Bill");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    if (menuCount >= foodItems.length) {
                        System.out.println("Menu is Full!");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Food Name: ");
                    String name = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    foodItems[menuCount++] = new FoodItem(name, price);

                    System.out.println("Food Item Added Successfully!");
                    break;

                case 2:
                    System.out.println("\n----- MENU -----");

                    if (menuCount == 0) {
                        System.out.println("No Food Items Available!");
                    }

                    for (int i = 0; i < menuCount; i++) {
                        FoodItem f = foodItems[i];

                        System.out.println("Item ID: " + f.itemId
                                + " | Name: " + f.itemName
                                + " | Price: " + f.price);
                    }
                    break;

                case 3:
                    if (orderCount >= orders.length) {
                        System.out.println("Order List is Full!");
                        break;
                    }

                    System.out.print("Enter Food ID: ");
                    int fid = sc.nextInt();

                    FoodItem selected = null;

                    for (int i = 0; i < menuCount; i++) {
                        if (foodItems[i].itemId == fid) {
                            selected = foodItems[i];
                            break;
                        }
                    }

                    if (selected == null) {
                        System.out.println("Food Item Not Found!");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    if (qty <= 0) {
                        System.out.println("Invalid Quantity!");
                        break;
                    }

                    System.out.print("Table Number: ");
                    int table = sc.nextInt();

                    orders[orderCount++] =
                            new Order(selected, qty, table);

                    System.out.println("Order Placed Successfully!");
                    break;

                case 4:
                    System.out.println("\n----- Customer Orders -----");

                    if (orderCount == 0) {
                        System.out.println("No Orders Found!");
                    }

                    for (int i = 0; i < orderCount; i++) {
                        Order o = orders[i];

                        System.out.println("Order ID: " + o.orderId
                                + " | Item: " + o.fooditem.itemName
                                + " | Qty: " + o.quantity
                                + " | Table: " + o.tableNumber
                                + " | Amount: " + o.totalPrice);
                    }
                    break;

                case 5:
                    double grandTotal = 0;

                    System.out.println("\n===== Generate BILL =====");

                    if (orderCount == 0) {
                        System.out.println("No Orders to Generate Bill!");
                        break;
                    }

                    for (int i = 0; i < orderCount; i++) {
                        Order o = orders[i];

                        System.out.println(o.fooditem.itemName
                                + " | Qty: " + o.quantity
                                + " | Total Price: " + o.totalPrice);

                        grandTotal += o.totalPrice;
                    }

                    System.out.println("--------------------------------");
                    System.out.println("Grand Total: Rs. " + grandTotal);
                    System.out.println("--------------------------------");
                    break;

                case 6:
                    System.out.println("System Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}