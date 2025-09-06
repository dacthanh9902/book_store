package org.example;

public class Books {
    private String title;
    private String author;
    private String publisher;
    private String isbn;
    private int stockQuantity;
    private double price;

    public Books(String title, String author, String publisher, String isbn, int stockQuantity, double price) {
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.isbn = isbn;
        this.stockQuantity = stockQuantity;
        this.price = price;
    }


    public void reduceStock(int quantity) {
        if (quantity <= stockQuantity) {
            this.stockQuantity -= quantity;
        } else {
            throw new IllegalArgumentException("Không đủ số lượng trong kho");
        }
    }

    public void increaseStock(int quantity) {
        this.stockQuantity += quantity;
    }


    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
    public int getStockQuantity() {
        return stockQuantity;
    }

    public double getPrice() {
        return price;
    }
}