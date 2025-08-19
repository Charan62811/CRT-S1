package Java;

public class Stringss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int u=0,l=0,d=0,s=0,sym=0;
		String st="Dear Students @2027";
		for(char c:st.toCharArray()) {
			if(Character.isUpperCase(c)) {
				u++;
			}
			else if(Character.isLowerCase(c)) {
				l++;
			}
			else if(Character.isDigit(c)) {
				d++;
			}
			else if(Character.isSpace(c)) {
				s++;
			}
			else {
				sym++;
			}
		}
		System.out.println("Upper Case:"+u);
		System.out.println("lower Case:"+l);
		System.out.println("Digits:"+d);
		System.out.println("Spaces:"+s);
		System.out.println("Symbols:"+sym);
		

	}

}
