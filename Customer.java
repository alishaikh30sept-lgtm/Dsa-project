public class Customer {

    int customerId;
    String customerName;

    Customer(int id, String name) {
        customerId = id;
        customerName = name;
    }

    void displayCustomer() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
    }
}