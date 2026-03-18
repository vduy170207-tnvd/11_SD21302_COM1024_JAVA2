package bài4;

public class ElectronicsProduct extends Product {
	private int warranty;

    public ElectronicsProduct(String id, String name, double price, int warranty) {
        super(id, name, price);
        setWarranty(warranty);
    }

    public int getWarranty() {
        return warranty;
    }

    public void setWarranty(int warranty) {
        if(warranty < 0) {
            throw new IllegalArgumentException("Warranty >= 0");
        }
        this.warranty = warranty;
    }

    @Override
    public double getFinalPrice() {
        return price + (price * 0.1);
    }

    @Override
    public String toString() {
        return super.toString() + " | Warranty: " + warranty;
    }
}
