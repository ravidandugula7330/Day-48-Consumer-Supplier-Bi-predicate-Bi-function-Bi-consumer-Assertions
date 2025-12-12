package java8;

public class AssetionExamples {

	public static void main(String[] args) {
		//simple version
		/*int age=20;
		assert(age>=28);
		System.out.println("valid student age : "+age);*/
		
		//argumented version
		int marks=120;
		assert(marks<=100):"marks cannot exceed 100! you entered "+marks;
		System.out.println("marks : "+marks);
		

	}

}
