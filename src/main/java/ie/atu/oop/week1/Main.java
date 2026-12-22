package ie.atu.oop.week1;

public class Main {
    public static void main(String[] args) {
        Book book = new Book("Java Programming", 45.00, "John Smith");
        Invoice invoice = new Invoice("INV-1001", 75.0);
        System.out.println(book.getDisplayText());
        System.out.println(invoice.getDisplayText());
    }
}