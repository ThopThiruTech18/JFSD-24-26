package in.versionit.operators;

public class ArithmeticOperators {
	
	
	public static void main(String[] args) {
		
		int a=10;
		int b=20;
		
		//ArithmeticOperators
	   System.out.println(a+b);
	   System.out.println(a-b);
	   System.out.println(a*b);
	   System.out.println(a/b);
	   System.out.println(a%b);// 10%20==>10,  19%20==>19,21%20==>1
	   
	 //Comparison/Relational Operators
	   
	   System.out.println(a > b);  //10>20  --> false
	   System.out.println(a >= b); //10>=20 --> false
	   System.out.println(a < b);  //10<20 --> true
	   System.out.println(a <= b); //10<=20 --> true
	   System.out.println(a == b); //10==20 --> false
	   System.out.println(a != b); //10!=20 --> true
	   
		
//	   Logical Operator:
	   
	   //And Operator
	   System.out.println("And Operator....");
	   System.out.println(true && true&& true);
	   System.out.println(true && true&& false);
	   System.out.println(true && false && false);
	   System.out.println(false && false&& false);
	   
	   //Or-Operator
	   System.out.println(true || true|| true);//true
	   System.out.println(true || true|| false); //true
	   System.out.println(true || false || false); //true
	   System.out.println(false || false|| false); //false
	   
	   //not Operator
	   
	   System.out.println(!true); //false
	   System.out.println(!false); //true
	   
	   
//	   Unery Operator:
	   
//	   Increment
//	   Pre  --> same line incr/decr by 1
//	   post --> next line
	   int c=1;
	   System.out.println(++c); //2
	   System.out.println(c);  //2
	   System.out.println(c++);//2
	   System.out.println(++c);//2+1+1=4
	   System.out.println(c);//4
	   System.out.println(c++);//4
	   System.out.println(++c);//6
	   System.out.println(c);//6
	   System.out.println(c++);//6
	   System.out.println(++c);//8
	   
	   System.out.println(--c);//7
	   System.out.println(c--);//7
	
	   
	   
	   
	   
	   
	   
	   
	   
	}

}
