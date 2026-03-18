package bài4;

public class FoodProduct extends Product{
	private int expiryDays;

    public FoodProduct(String id, String name, double price, int expiryDays) {
        super(id, name, price);
        setExpiryDays(expiryDays);
    }

    public int getExpiryDays() {
        return expiryDays;
    }

    public void setExpiryDays(int expiryDays) {
        if(expiryDays <= 0) {
            throw new IllegalArgumentException("ExpiryDays > 0");
        }
        this.expiryDays = expiryDays;
    }

    @Override
    public double getFinalPrice() {
        return price;
    }

    @Override
    public String toString() {
        return super.toString() + " | ExpiryDays: " + expiryDays;
    }
}
