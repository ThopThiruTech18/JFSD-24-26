package in.versionit.operators;

public class Example {
	
	
	public static void main(String[] args) {
		
		int age=19;
		
		boolean isEligible1=(age>=18)?true:false;
		System.out.println(isEligible1);
		
		String isEligible2=(age>=18)?"Your eligible for the Voting":"Your not eligible for the Voting";
		System.out.println(isEligible2);
	}

}
