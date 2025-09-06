package org.example;

public class App {
    private Cart cart;
    private User user;public App() {
        this.cart = new Cart(new User("default_user", "password"));
        this.user = cart.getUser(); // Giả sử Cart có phương thức getUser()
    }

    // Getter cho Cart
    public Cart getCart() {
        return cart;
    }

    // Getter cho User
    public User getUser() {
        return user;
    }

    public void run() {
        // Logic chạy ứng dụng
    }
    public static void main(String[] args) {
        User user = new User("john_doe", "password123");
        user.setFullName("John Doe");
        user.setEmail("john.doe@example.com");
        user.setAddress("1234 Main St.");
        user.setPhone("123-456-7890");


        // Khởi tạo sách
        Books book1 = new Books("Learn Java", "John Doe", "Tech Publishers", "1234567890", 20, 29.99);
        Books book2 = new Books("Mastering Python", "Jane Smith", "Tech Publishers", "0987654321", 10, 39.99);

        Cart cart = new Cart(user);
        cart.addProduct(book1, 5);

        cart.addProduct(book2, 3);

        // Tạo đơn hàng từ giỏ hàng
        Order order = new Order(user, cart.getItems());
        System.out.println("Order status: " + order.getStatus());


        System.out.println("Stock for 'Learn Java' after cancellation: " + book1.getStockQuantity());
    }
}
