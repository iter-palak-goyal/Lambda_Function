package execution;

import java.util.function.Consumer;
import java.util.function.Predicate;

import lambdafunction.Concrete;
import lambdafunction.MyThread2;

public class JavaApp {
	public static void execution() {
		
		Concrete.INTERFACE.incomplete();
		
		Concrete.OPERATION.addition(6,9);
		
		Concrete.INHERIT_INTERFACE.incomplete();
		
		System.out.println(Concrete.MATH.additions(450.0,345.5));
		
		MyThread2.thread.start();
		
		Consumer<String> consumer = (String s) -> {
			System.out.println("Heellooo!! " + s);
		};
		consumer.accept("Raja");
		
		Predicate<Integer> isEvenAndPositive = (n) -> ((n>0)&&(n%2 == 0));
		System.out.println(isEvenAndPositive.test(78));
	}
}
