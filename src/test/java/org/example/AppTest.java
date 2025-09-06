package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for simple App.
 */
public class AppTest {
    private App app;

    @BeforeEach
    public void setUp() {
        // Khởi tạo App trước mỗi bài kiểm thử
        app = new App();
    }

    @Test
    public void testAppInitialization() {
        assertNotNull(app.getCart(), "Cart should be initialized.");
        assertNotNull(app.getUser(), "User should be initialized.");
    }
    @Test
    public void testMainMethod() {
        // Gọi hàm main trực tiếp
        App.main(new String[]{});

        // Nếu muốn, có thể assert thêm để chắc chắn App được tạo
        App appInstance = new App();
        assertNotNull(appInstance.getCart(), "Cart should not be null after running main.");
        assertNotNull(appInstance.getUser(), "User should not be null after running main.");
    }

    @Test
    public void testAppRun() {
        assertDoesNotThrow(() -> app.run(), "App should run without errors.");
    }
    @Test
    public void test_create_cart_and_add_Product() {
        // Thêm các test liên quan đến giỏ hàng và sản phẩm
        User user = new User("john_doe", "password123");
        Books book1 = new Books("Learn Java", "John Doe", "Tech Publishers", "1234567890", 20, 29.99);
        Cart cart = new Cart(user);
        cart.addProduct(book1, 5);

        // Kiểm tra giỏ hàng
        assertEquals(5, cart.getItems().get(0).getQuantity());
        assertEquals(20, book1.getStockQuantity());

        Order order = new Order(user, cart.getItems());
        order.checkout();
        assertEquals(15, book1.getStockQuantity());
    }

    @Test
    public void test_cancel_order_and_restore_Stock() {
        // Tạo đơn hàng và hủy đơn hàng
        User user = new User("john_doe", "password123");
        Books book1 = new Books("Learn Java", "John Doe", "Tech Publishers", "1234567890", 10, 29.99);
        Cart cart = new Cart(user);
        cart.addProduct(book1, 5);
        assertEquals(10, book1.getStockQuantity());

        Order order = new Order(user, cart.getItems());
        order.checkout();


        assertEquals(5, book1.getStockQuantity());


        order.cancel();  // Hủy đơn hàng


        assertEquals(10, book1.getStockQuantity());
    }
    @Test
    public void testReduceStockWithInsufficientQuantity() {
        Books book = new Books("Java Programming", "Author", "Publisher", "123456789", 5, 50.0);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            book.reduceStock(10);  // Yêu cầu giảm số lượng vượt quá tồn kho
        });
        assertEquals("Không đủ số lượng trong kho", exception.getMessage());
    }
    @Test
    public void testAddProductWithInsufficientStock() {
        Books book = new Books("Learn Java", "John Doe", "Tech Publishers", "1234567890", 5, 29.99);
        Cart cart = new Cart(new User("john_doe", "password123"));
        cart.addProduct(book, 10);  // Cố gắng thêm số lượng vượt quá tồn kho
        assertEquals(5, cart.getItems().get(0).getQuantity());  // Giới hạn số lượng mua tối đa
    }

}
