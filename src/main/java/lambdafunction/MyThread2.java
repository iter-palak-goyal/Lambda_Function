package lambdafunction;

public class MyThread2{
	public static final Runnable RUNNABLE = () -> {
		System.out.println("run method");
	};
	public static final Thread thread = new Thread(RUNNABLE);
	
	

}
