package day1;

class Inheritance2 {
	 void dog() {
		 System.out.println("dog");
	 }
	 void bark() {
		 System.out.println("bark"); 
	 }
}
class Child extends Inheritance2{
	void dog2() {
		 System.out.println("dog");
	 }
	 void bark2() {
		 System.out.println("bark"); 
	 }
}
public class Inheritance{
	public static void main(String[] args) {
		Child obj=new Child();
		obj.dog2();
		}
}
