package ie.atu.oop.week1;

public class Invoice implements Printable {
    private final String invoiceNumber;
    private final double total;
    public Invoice(String invoiceNumber, double total) {
        this.invoiceNumber = invoiceNumber;
        this.total = total;
    }
    @Override
    public String getDisplayText() {
        return "Invoice: " + invoiceNumber + " | Total: " + total;
    }
}
