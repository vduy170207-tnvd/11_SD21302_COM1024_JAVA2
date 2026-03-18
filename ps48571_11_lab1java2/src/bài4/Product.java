package bài4;

public class Product {
	protected String id;
    protected String name;
    protected double price;

    public Product() {}

    public Product(String id, String name, double price) {
        setId(id);
        setName(name);
        setPrice(price);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if(id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID không được rỗng");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name không được rỗng");
        }
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if(price <= 0) {
            throw new IllegalArgumentException("Price phải > 0");
        }
        this.price = price;
    }

   

    @Override
    public String toString() {
        return id + " | " + name + " | " + price + " | Final: " + getFinalPrice();
    }
	    
	    public double getFinalPrice() {
	        return price;
	    }

	   
	}


