package Java;
class Box{
	int len,wid,area;
	Box(){//Default constructor
      System.out.println("I am a default constructor");
      
		
	}
	Box(int l){//Its a parametrized constructor
		len=l;
		System.out.println("Constructor with 1 parameter");
		System.out.println(l);
	}
	Box(int l,int w){//Constructor overloading
		len=l;
		wid=w;
		area=l*w;
		System.out.println("Constructor overloading");
		System.out.println("Area is:"+area);
	}
}

public class constructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Box b1=new Box();//directly calls the default constructor
		Box b2=new Box(1);//directly calls
		Box b=new Box(5,3);//directly calls constructor vth 1 parameterrr
		

	}

}
