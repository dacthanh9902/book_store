package org.example;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private User user;
    private List<CartItem> items;

    public Cart(User user) {
        this.user = user;
        this.items = new ArrayList<>();
    }

    // Thêm sản phẩm
    public void addProduct(Books book, int quantity) {
        // Kiểm tra số lượng có đủ trong kho hay không
        if (quantity > book.getStockQuantity()) {
            quantity = book.getStockQuantity();  // Nếu không đủ, chỉ thêm số lượng có sẵn trong kho
        }

        for (CartItem item : items) {
            if (item.getBook().equals(book)) {
                int newQuantity = item.getQuantity() + quantity;
                if (newQuantity > book.getStockQuantity()) {
                    newQuantity = book.getStockQuantity();  // Đảm bảo không vượt quá số lượng tồn kho
                }
                item.setQuantity(newQuantity);  // Cập nhật số lượng trong giỏ hàng
                return;  // Kết thúc nếu sản phẩm đã có trong giỏ
            }
        }

        // Nếu sách chưa có trong giỏ, thêm sản phẩm mới vào giỏ hàng
        CartItem item = new CartItem(book, quantity);  // Tạo đối tượng CartItem
        this.items.add(item);  // Thêm sản phẩm vào giỏ hàng
    }



    public List<CartItem> getItems() {
        return items;
    }

    public User getUser() {
        return user;
    }
}
