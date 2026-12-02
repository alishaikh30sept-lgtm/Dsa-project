public class Main {

    public static void main(String[] args) {

        // Creating Customer
        Customer customer = new Customer(1, "Ali");

        System.out.println("===== CUSTOMER DETAILS =====");
        customer.displayCustomer();

        // Creating Food Items
        FoodItem food1 = new FoodItem(1, "Burger", 500);
        FoodItem food2 = new FoodItem(2, "Pizza", 1200);
        FoodItem food3 = new FoodItem(3, "Fries", 250);

        // Creating Canteen Manager
        CanteenManager manager = new CanteenManager();

        // Adding Food to Menu
        manager.addFood(food1);
        manager.addFood(food2);
        manager.addFood(food3);

        // Searching Food
        System.out.println("\n===== FOOD SEARCH =====");
        manager.searchFood("Burger");

        // Creating First Order
        Order order = new Order(101, 5);

        order.addItem(food1, 2);
        order.addItem(food2, 1);
        order.addItem(food3, 2);

        // Displaying Order
        System.out.println("\n===== ORDER DETAILS =====");
        order.displayOrder();

        // Adding Order to Manager
        manager.addOrder(order);

        // Searching Order
        System.out.println("\n===== SEARCH ORDER =====");
        manager.searchOrder(101);

        // Processing Order
        System.out.println("\n===== PROCESS ORDER =====");
        manager.processOrder();

        // Checking Pending Orders
        System.out.println("\n===== CHECK PENDING ORDERS =====");
        manager.processOrder();

    }
}