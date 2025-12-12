package java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerExample {

	public static void main(String[] args) {
		Consumer<String> c=s->System.out.println(s);
		c.accept("welcome to java 8 !");
		
		
		//printing Square
		Consumer<Integer> c1=n->System.out.println(n*n);
		c1.accept(6);
		
		//converting square into upperCase
		Consumer<String> c2=s->System.out.println(s.toUpperCase());
		c2.accept("raveendar");
		
		List<String>languages=Arrays.asList("java","python","c++","kotlin");
		Consumer<String>printer=lang->System.out.println("Language : "+lang);
		languages.forEach(printer);
		
		//custom
		Consumer<Employee>employee=e->System.out.println("Employee : "+e.getName()+", Salary : "+e.getSalary());
		Employee e1=new Employee("Ravi",50000);
		Employee e2=new Employee("vamshi",80000);
		employee.accept(e1);
		employee.accept(e2);
		
	}

}
