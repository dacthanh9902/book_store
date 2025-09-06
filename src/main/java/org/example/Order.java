package org.example;

import java.util.List;

public class Order {
    private User user;
    private List<CartItem> items;
    private String status;

    public Order(User user, List<CartItem> items) {
        this.user = user;
        this.items = items;
        this.status = "PENDING";
    }

    public void checkout() {
        for (CartItem item : items) {
            Books book = item.getBook();
            int quantityToBuy = item.getQuantity();
            book.reduceStock(quantityToBuy);  // Giảm tồn kho
        }
        this.status = "COMPLETED";
    }

    public void cancel() {
        for (CartItem item : items) {
            Books book = item.getBook();
            int quantityToRestore = item.getQuantity();
            book.increaseStock(quantityToRestore);  // Khôi phục lại số lượng tồn kho
        }
        this.status = "CANCELED";
    }


    public String getStatus() {
        return status;
    }


    public List<CartItem> getItems() {
        return items;
    }
}
