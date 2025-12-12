package java8;

import java.util.function.BiPredicate;

public class Bi_predicateExamples {

	public static void main(String[] args) {
		//sum and even
		BiPredicate<Integer, Integer>isSumEven=(a,b)->(a+b)%2==0;
		System.out.println(isSumEven.test(10, 20));
		System.out.println(isSumEven.test(11, 20));
		
		//comparing two String (Equal or not) case in sensitive
		//check if one number is divide another
		//check if both string have same length
		//check if two employees have same length
		
		//custom
		BiPredicate<Employee, Employee>sameSalary=(e1,e2)->e1.getSalary()==e2.getSalary();
		Employee e1=new Employee("ravi",25000);
		Employee e2=new Employee("harsh",30000);
		Employee e3=new Employee("vinay",30000);
		System.out.println(sameSalary.test(e2, e3));
		System.out.println(sameSalary.test(e1, e3));
	}

}
