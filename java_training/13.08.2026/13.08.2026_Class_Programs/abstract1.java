package day2;
abstract class demotv{
	abstract void run();
	abstract void stop();
}
class abstract2 extends demotv{
	@Override
	public void run() {
		System.out.println("run");
	}
	@Override
    public void stop() {
		System.out.println("stop");
		
	}
	
}
public class abstract1{
	public static void main(String[] args) {
		demotv a=new abstract2();
		a.run();
		a.stop();
		
	}

}
