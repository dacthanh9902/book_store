package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CartTest {

    @Test
    public void testAddProductToCartWithSufficientStock() {
        Books book1 = new Books("Learn Java", "John Doe", "Tech Publishers", "1234567890", 20, 29.99);
        User user = new User("john_doe", "password123");
        Cart cart = new Cart(user);
        cart.addProduct(book1, 5);
        assertEquals(5, cart.getItems().get(0).getQuantity());
        assertEquals(20, book1.getStockQuantity());

        Order order = new Order(user, cart.getItems());
        order.checkout();

        assertEquals(15, book1.getStockQuantity());
    }
    @Test
    public void testAddSameProductIncreasesQuantity() {
        Books book = new Books("Learn Java", "John Doe", "Tech Publishers", "1234567890", 10, 29.99);
        Cart cart = new Cart(new User("john_doe", "password123"));

        cart.addProduct(book, 3);
        cart.addProduct(book, 2); // cộng dồn

        assertEquals(5, cart.getItems().get(0).getQuantity(),
                "Quantity should increase when adding the same product.");
    }
    @Test
    public void testAddProductExceedingStock() {
        Books book = new Books("Mastering Java", "Jane Smith", "Tech Publishers", "0987654321", 5, 39.99);
        Cart cart = new Cart(new User("john_doe", "password123"));

        cart.addProduct(book, 10); // vượt tồn kho

        assertEquals(5, cart.getItems().get(0).getQuantity(),
                "Quantity should be limited to stock quantity (5).");
    }
    @Test
    public void testAddSameProductExceedingStock() {
        Books book = new Books("Spring Boot", "Alice", "Tech Publishers", "1122334455", 7, 49.99);
        Cart cart = new Cart(new User("john_doe", "password123"));

        cart.addProduct(book, 5);
        cart.addProduct(book, 5); // tổng cộng 10 > tồn kho 7

        assertEquals(7, cart.getItems().get(0).getQuantity(),
                "Quantity should be capped at stock quantity (7).");
    }


}
