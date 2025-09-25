package in.versionit.conditionalstatement;

public class SwitchCaseExamples {
	
	public static void main(String[] args) {
		
		int roomNo=6;
		switch (roomNo) {
		
		case 1: System.out.println("Room No 1-Bulb ON");
				break;
		case 2: System.out.println("Room No 2-Bulb ON");
				break;
		case 3: System.out.println("Room No 3-Bulb ON");
				break;
		case 4: System.out.println("Room No 4-Bulb ON");
				break;
		case 5: System.out.println("Room No 5-Bulb ON");
				break;
		default:
				System.out.println("Please provide the valid room no(1,2,3,4,5)");
		
		}
		
		
	}

}
