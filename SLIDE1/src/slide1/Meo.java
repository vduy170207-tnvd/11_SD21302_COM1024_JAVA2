package slide1;

public class Meo extends Animal {
	public Meo(String name, int age) {
		super(name,age);
	}
public void meow() {
	System.out.println(name +"kêu:Meo Meo");
}
@Override
public void sound () {
	System.out.println("mèo kêu");
}



}
