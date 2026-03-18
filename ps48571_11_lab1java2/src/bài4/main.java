package bài4;

import java.util.ArrayList;



public class main {
	

	    public static void main(String[] args) {

	        ArrayList<Product> listproduct = new ArrayList<Product>();

	       
	        Product p1 = new Product("P01", "Áo thun", 10);
	        listproduct.add(p1);

	        listproduct.add(new Product("P02", "Áo sơ mi", 12));

	        
	        listproduct.add(new ElectronicsProduct("E01", "Laptop", 1000, 12));
	        listproduct.add(new ElectronicsProduct("E02", "Điện thoại", 500, 6));

	       
	        listproduct.add(new FoodProduct("F01", "Sữa", 20, 10));
	        listproduct.add(new FoodProduct("F02", "Bánh mì", 5, 2));

	        
	        for (Product p : listproduct) {
	            System.out.println(p.toString());
	        }
	    }
	}


