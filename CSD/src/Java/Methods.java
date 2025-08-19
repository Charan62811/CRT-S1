package Java;
class Student{
	String s_name;
	static int marks;
}

public class Methods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student();
		s1.s_name="Alice";
		Student.marks=20;
		Student s2=new Student();
		s2.s_name="Bob";
		Student.marks=25;
		

	}

}
