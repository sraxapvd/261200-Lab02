// 680610791 Sirada Deelom
public class Book {
    String title;
    String author;
    double price;

    public Book() {
        this("Unknow title","Unknow author", 0.0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        if (price > 0)
            this.price = price;
    }

    public String getDetails() {
        return "Title: " + this.title + "\n" +
                "Author: " + this.author + "\n" +
                "Price: " + this.price + "\n";
    }

    public void updatePrice(double newPrice){
        if (newPrice > 0)
            this.price = newPrice;

    }

    public void applyDiscount(double discountPercent) {
        if (discountPercent > 0.00 && discountPercent < 100.00) {
            this.price = this.price - (this.price * discountPercent / 100.0);
            System.out.printf("Discount of %.2f%% applied. New price: %.2f%n", discountPercent, this.price);
        } else {
            System.out.println("Error: Discount percentage must be greater than 0.00 and less than 100.00. Price not updated.");
        }
    }
}
