
public class Main {

    public static void main(String[] args) {

        FoodItem food1 = new FoodItem(1, "Burger", 500);
        FoodItem food2 = new FoodItem(2, "Pizza", 1200);
        FoodItem food3 = new FoodItem(3, "Fries", 250);

        Order order = new Order(101, 5);

        order.addItem(food1, 2);
        order.addItem(food2, 1);
        order.addItem(food3, 2);

        order.displayOrder();

    }
}
