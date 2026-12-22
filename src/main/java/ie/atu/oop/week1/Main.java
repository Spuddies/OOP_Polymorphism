package ie.atu.oop.week1;

public class Main {
    public static void main(String[] args) {
        Printable first = new Book("Java Programming", 45.00, "John Smith");
        Printable second = new Invoice("INV-1001", 75.0);
        System.out.println(first.getDisplayText());
        System.out.println(second.getDisplayText());
        System.out.println(first.calculatePrice());
    }
}