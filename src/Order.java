// Update 2: Minor change for Week 6 task

import java.util.Date;



class Order {

    private int orderId;

    private int customerId;

    private String customerName;

    private int productId;

    private float amount;

    private Date orderDate;



    // Constructor

    public Order(int orderId, int customerId, String customerName, int productId, float amount, Date orderDate) {

        this.orderId = orderId;

        this.customerId = customerId;

        this.customerName = customerName;

        this.productId = productId;

        this.amount = amount;

        this.orderDate = orderDate;

    }



    // Getters (Accessors)

    public int getOrderId() {

        return orderId;

    }



    public int getCustomerId() {

        return customerId;

    }



    public String getCustomerName() {

        return customerName;

    }



    public int getProductId() {

        return productId;

    }



    public float getAmount() {

        return amount;

    }



    public Date getOrderDate() {

        return orderDate;

    }



    // Setters (Mutators)

    public void setOrderId(int orderId) {

        this.orderId = orderId;

    }



    public void setCustomerId(int customerId) {

        this.customerId = customerId;

    }



    public void setCustomerName(String customerName) {

        this.customerName = customerName;

    }



    public void setProductId(int productId) {

        this.productId = productId;

    }



    public void setAmount(float amount) {

        this.amount = amount;

    }



    public void setOrderDate(Date orderDate) {

        this.orderDate = orderDate;

    }



    // CreateOrder Method (Dummy Implementation)

    public void createOrder() {

        System.out.println("Order created successfully.");

    }



    // EditOrder Method (Dummy Implementation)

    public void editOrder(int orderId) {

        System.out.println("Order with ID " + orderId + " has been edited.");

    }

}



// Demo Class

public class Demo {

    public static void main(String[] args) {

        // Create an instance of the Order class

        Order order = new Order(1, 101, "John Doe", 202, 150.75f, new Date());



        // Display order details

        System.out.println("Order ID: " + order.getOrderId());

        System.out.println("Customer ID: " + order.getCustomerId());

        System.out.println("Customer Name: " + order.getCustomerName());

        System.out.println("Product ID: " + order.getProductId());

        System.out.println("Amount: " + order.getAmount());

        System.out.println("Order Date: " + order.getOrderDate());



        // Call createOrder and editOrder methods

        order.createOrder();

        order.editOrder(order.getOrderId());

    }

}

