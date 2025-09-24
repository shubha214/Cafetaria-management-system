import java.util.ArrayList;
import java.util.Scanner;

// Represents a menu item
class Item {
    String name;
    double price;

    Item(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

// Represents an order
class Order {
    ArrayList<Item> items = new ArrayList<>();

    void addItem(Item item) {
        items.add(item);
    }

    double calculateTotal() {
        double total = 0;
        for (Item item : items) {
            total += item.price;
        }
        return total;
    }

    void displayOrder() {
        System.out.println("Your Order:");
        for (Item item : items) {
            System.out.println("- " + item.name + " : $" + item.price);
        }
        System.out.println("Total: $" + calculateTotal());
    }
}

public class Cafeteria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create menu
        ArrayList<Item> menu = new ArrayList<>();
        menu.add(new Item("Burger", 5.0));
        menu.add(new Item("Pizza", 8.0));
        menu.add(new Item("Sandwich", 4.0));
        menu.add(new Item("Coffee", 2.5));
        menu.add(new Item("Tea", 1.5));

        Order order = new Order();
        boolean ordering = true;

        System.out.println("=== Welcome to the Cafeteria ===");

        while (ordering) {
            System.out.println("\nMenu:");
            for (int i = 0; i < menu.size(); i++) {
                Item item = menu.get(i);
                System.out.println((i + 1) + ". " + item.name + " - $" + item.price);
            }
            System.out.println((menu.size() + 1) + ". Checkout");

            System.out.print("Select item number: ");
            int choice = sc.nextInt();

            if (choice >= 1 && choice <= menu.size()) {
                order.addItem(menu.get(choice - 1));
                System.out.println(menu.get(choice - 1).name + " added to your order.");
            } else if (choice == menu.size() + 1) {
                ordering = false;
                order.displayOrder();
                System.out.println("Thank you for visiting!");
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }

        sc.close();
    }
}
