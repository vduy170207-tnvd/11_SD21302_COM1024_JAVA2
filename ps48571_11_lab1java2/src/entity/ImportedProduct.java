package entity;

public class ImportedProduct extends product {
	private double importTaxrate;
	private double shippingFee;
	
	
	public ImportedProduct(String id, String name, double basePrice) {
		super(id, name, basePrice);
	}
	public ImportedProduct(String id, String name, double basePrice,double importTaxrate, double shippingFee) {
		super(id, name, shippingFee);
		this.setBasePrice(basePrice); 
		this.setBasePrice(basePrice);
	}
	public double getImportTaxrate() {
		return importTaxrate;
	}
	public boolean setImportTaxrate(double ImportTaxrate) {
		if(importTaxrate >=0 && importTaxrate <= 1) {
			this.importTaxrate = importTaxrate;
			return true;
		}
		return false;
		
	}
	public double getShippingFee() {
		return shippingFee;
	}
	public boolean setShippingFee(double shippingFee) {
		if(shippingFee >= 0) {
			this.shippingFee = shippingFee;
			return true;
		}return false;
		
	}
	@Override
	public double finalbasePrice() {
		// TODO Auto-generated method stub
		return super.finalbasePrice()+super.finalbasePrice()*importTaxrate+shippingFee;
	}
	@Override
	public String toString() {
		return super.toString() + "ImportedProduct [importTaxrate=" + importTaxrate + ", shippingFee=" + shippingFee
				+   "]";
	}
	
	

}
