package slide1;


import java.util.ArrayList;

public class mainslide1 {
	
	public static void main(String[] agrs) {
		ArrayList<Animal>listAnimal= new ArrayList <Animal>();
		listAnimal.add(new Dog("Lu",3));
		listAnimal.add(new Meo("Na",1));
		for(Animal a : listAnimal) {
			a.eat();
			a.sleep();
			for(Animal a1 : listAnimal) {
			    a1.eat();
			    a1.sleep();
			    a1.

			    if(a1 instanceof Dog d) {
			        d.park();
			    }
			    else if(a1 instanceof Meo c) {
			        c.meow();
			    }
			}
	//	Maytinh maytinh= new Maytinh();
		//System.out.println(maytinh.tinhtong(4, 8));	
		//System.out.println(maytinh.tinhtong(3.5, 8));
		//System.out.println(maytinh.tinhtong(4, 8,10));
	}
	}
}