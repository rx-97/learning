package w3;

public class Book {
    private String title;
    private double price;
    private int stock;

    public Book(String title, double price, int stock) {
        setPrice(price);
        setStock(stock);
        setTitle(title);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("书名不能为空");
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price <= 0) throw new IllegalArgumentException("价格必须大于 0");
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) throw new IllegalArgumentException("库存不能为负");
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Book{title='" + title + "', price=" + price + ", stock=" + stock + "}";
    }
}