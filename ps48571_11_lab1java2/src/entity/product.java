package entity;

public class product {
	private String id ;
	
	public product() {}
	
	public product(String id, String name, double basePrice) {
		super();
		this.setId(id);
		this.name = name;
		this.setBasePrice(basePrice); ;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		if(id !=("")) {
			this.id = id;
		}else {
			System.out.println("Id không được để rỗng ");
		}
	
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getBasePrice() {
		return basePrice;
	}
	public void setBasePrice(double basePrice) {
		if(basePrice >=0) {
			this.basePrice = basePrice;
		}else {
			System.out.println("Giá lớn hơn 0");
		}
	}
	public double finalbasePrice() {
		return this.basePrice;	
	}
	
	
	private String name ;
	double basePrice ;
	@Override
	public String toString() {
		return "product [id=" + id + ", name=" + name + ", basePrice=" + basePrice +"finalbasePrice()="+finalbasePrice()+ "]";
	}
}
