package slide1;

public class Dog extends Animal {
	public Dog(String name, int age) {
		super(name,age);
	}
	public void park() {
		System.out.println(name + " sủa: gâu gâu");
	} 
	@Override
	public void sound() {
		System.out.println("chó sủa");
	}

}
