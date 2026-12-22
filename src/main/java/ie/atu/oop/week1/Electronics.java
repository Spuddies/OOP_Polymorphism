package ie.atu.oop.week1;

public class Electronics extends Product {
    private int warrantyMonths;

    public Electronics(String name, double price,int warrantyMonths) {
        super(name, price);
        this.warrantyMonths = warrantyMonths;

    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public double calculatePrice() {
        return getPrice() * 0.95;
    }

    @Override
    public String toString() {
        return "Electronics{" +
                "warrantyMonths=" + warrantyMonths +
                '}';
    }
}
