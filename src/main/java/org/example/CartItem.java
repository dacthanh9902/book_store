package org.example;

public class CartItem {
    private Books book;
    private int quantity;

    public CartItem(Books book, int quantity) {
        this.book = book;
        this.quantity = quantity;
    }

    public Books getBook() {
        return book;
    }

    public int getQuantity() {
        return quantity;
    }

    // thay đổi số lượng sản phẩm trong giỏ
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

