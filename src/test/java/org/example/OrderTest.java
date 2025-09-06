package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    @Test
    public void testCheckoutAndReduceStock() {
        Books book1 = new Books("Learn Java", "John Doe", "Tech Publishers", "1234567890", 10, 29.99);
        User user = new User("ngthanhf", "password123");
        Cart cart = new Cart(user);
        cart.addProduct(book1, 5);
        assertEquals(10, book1.getStockQuantity(), "Initial stock should be 10.");
        Order order = new Order(user, cart.getItems());
        order.checkout();

        assertEquals(5, book1.getStockQuantity(), "Stock quantity should be reduced to 5.");
    }
    @Test
    public void testCancelAndRestoreStock() {
        Books book1 = new Books("Learn Java", "John Doe", "Tech Publishers", "1234567890", 10, 29.99);
        User user = new User("ngthanhf", "password123");
        Cart cart = new Cart(user);
        cart.addProduct(book1, 5);

        // Create order and checkout
        Order order = new Order(user, cart.getItems());
        order.checkout();
        assertEquals(5, book1.getStockQuantity(), "Stock should be reduced to 5 after checkout.");

        // Cancel order and restore stock
        order.cancel();
        assertEquals(10, book1.getStockQuantity(), "Stock should be restored to 10 after cancellation.");
    }
    @Test
    public void testOrderStatusAfterCheckout() {
        Books book1 = new Books("Learn Java", "John Doe", "Tech Publishers", "1234567890", 10, 29.99);
        User user = new User("ngthanhf", "password123");
        Cart cart = new Cart(user);
        cart.addProduct(book1, 3);

        // Create and checkout order
        Order order = new Order(user, cart.getItems());
        order.checkout();

        assertEquals("COMPLETED", order.getStatus(), "Order status should be 'COMPLETED' after checkout.");
    }
    @Test
    public void testOrderStatusAfterCancel() {
        Books book1 = new Books("Learn Java", "John Doe", "Tech Publishers", "1234567890", 10, 29.99);
        User user = new User("ngthanhf", "password123");
        Cart cart = new Cart(user);
        cart.addProduct(book1, 2);

        // Create and cancel order
        Order order = new Order(user, cart.getItems());
        order.cancel();

        assertEquals("CANCELED", order.getStatus(), "Order status should be 'CANCELED' after cancellation.");
    }
    @Test
    public void testCheckoutWithMultipleItems() {
        Books book1 = new Books("Learn Java", "John Doe", "Tech Publishers", "1234567890", 10, 29.99);
        Books book2 = new Books("Advanced Java", "Jane Doe", "Tech Publishers", "0987654321", 20, 49.99);
        User user = new User("ngthanhf", "password123");
        Cart cart = new Cart(user);
        cart.addProduct(book1, 5);
        cart.addProduct(book2, 3);

        // Create order and checkout
        Order order = new Order(user, cart.getItems());
        order.checkout();

        assertEquals(5, book1.getStockQuantity(), "Stock for book1 should be reduced to 5.");
        assertEquals(17, book2.getStockQuantity(), "Stock for book2 should be reduced to 17.");
    }
    @Test
    public void testCancelWithMultipleItems() {
        Books book1 = new Books("Learn Java", "John Doe", "Tech Publishers", "1234567890", 10, 29.99);
        Books book2 = new Books("Advanced Java", "Jane Doe", "Tech Publishers", "0987654321", 20, 49.99);
        User user = new User("ngthanhf", "password123");
        Cart cart = new Cart(user);
        cart.addProduct(book1, 3);
        cart.addProduct(book2, 2);

        // Create and checkout order
        Order order = new Order(user, cart.getItems());
        order.checkout();
        order.cancel();

        assertEquals(10, book1.getStockQuantity(), "Stock for book1 should be restored to 10.");
        assertEquals(20, book2.getStockQuantity(), "Stock for book2 should be restored to 20.");
    }



}
