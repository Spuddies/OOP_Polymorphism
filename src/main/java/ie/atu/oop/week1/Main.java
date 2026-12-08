package ie.atu.oop.week1;

import java.util.ArrayList;


public class Main {

    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Book("Java Programming", 45.00, "John Smith"));
        products.add(new Software("Video Editor", 80.00, "Annual"));
        products.add(new Product("Notebook", 10.00));
        for (Product product : products) {
            System.out.println(product);
            System.out.printf("Final price: %.2f%n", product.calculatePrice());
        }
    }
}