package day1;

public class constructor {
	int a;
	
	 constructor(int a){
		 this.a=a;
		 System.out.println("show static");
	}

	public static void main(String[] args) {
		constructor obj=new constructor(10);
		System.out.println(obj.a);

	}

}
