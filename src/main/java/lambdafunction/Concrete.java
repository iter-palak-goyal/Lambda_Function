package lambdafunction;

public class Concrete{
	public static final Interface INTERFACE = () -> {
		System.out.println("Implementing the interface using lambda function.");
	};
	public static final Operation OPERATION = (int x, int y) -> {
		System.out.println("Implementing the operation using lambda function.");
		System.out.println(x+y);
	};
	public static final inheritInterface INHERIT_INTERFACE = () -> {
		System.out.println("Implementing the inherit interface using lambda function.");
		
	};
	public static final Maths MATH = (double a, double b) -> {
		return "Addition of a and b is: " + (a+b);
		
	};

}
