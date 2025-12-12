package java8;

import java.util.function.BiFunction;

public class Bi_FunctioExamples {

	public static void main(String[] args) {
	
		//adding two prices
		BiFunction<Double, Double, Double>totalPrice=(p1,p2)->p1+p2;
		System.out.println(totalPrice.apply(20.5,10.7));
		
		//combine first and last string
		//calculate percentage
		
		//custom
		BiFunction<Integer, Integer, String>topScorer=(m1,m2)->(m1>m2)? " student 1 is topper ":" student 2 is topper ";
		System.out.println(topScorer.apply(91, 88));

	}

}
