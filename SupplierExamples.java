package java8;

import java.time.LocalDateTime;
import java.util.function.Supplier;

public class SupplierExamples {

	public static void main(String[] args) {
		Supplier<String> message=()->"hello supplier";
		System.out.println(message.get());
		
		//generating Random Number
		Supplier<Integer>randomNumber=()->(int)(Math.random()*100);
		System.out.println("Random Number : "+randomNumber.get());
		System.out.println("Random Number : "+randomNumber.get());
		System.out.println("Random Number : "+randomNumber.get());
		System.out.println("Random Number : "+randomNumber.get());
		
		//generating  current date and time
		Supplier<LocalDateTime>datetime=()->LocalDateTime.now();
		System.out.println(datetime.get());
	}

}
