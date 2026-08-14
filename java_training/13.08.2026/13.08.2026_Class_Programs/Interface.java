package day2;

interface Subject{
	void apple();
}
interface Book {
	void son();
}
class Internship implements Subject,Book{
	@Override
	public void apple()
	{
		System.out.println("apple");
	}
	@Override
	public void son() {
		System.out.println("son");
	}
}
public class Interface{

	public static void main(String[] args) {
		Internship a=new Internship();
		a.apple();
		a.son();
		
	}

}
