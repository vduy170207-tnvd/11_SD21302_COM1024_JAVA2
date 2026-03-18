package entity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class main {
 public void main(String[]agrs) {
	 ArrayList<product>listproduct = new ArrayList<product>();
	 
	 product p1 = new product(" Ao01","thun",10);
	 listproduct.add(p1); 
	 listproduct.add (new product("Ao02", "Áo sơ mi ", 16));
	 listproduct.add(new ImportedProduct("Q01","Quần Tây", 14,0.1,1));	 
	 listproduct.add(new ImportedProduct("Q02","Quần Jean", 17,0.2,1));
	 for (product p: listproduct) {
		 System.out.println(p.toString());
	 }
	
}
}
