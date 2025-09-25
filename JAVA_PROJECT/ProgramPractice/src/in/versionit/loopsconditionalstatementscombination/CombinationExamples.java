package in.versionit.loopsconditionalstatementscombination;

public class CombinationExamples {

	public static void main(String[] args) {

		
 System.out.println();
		for (int i = 1; i <= 100; i++) { // 1 to 100==> 2,4,6,8...100

			if (i % 2 != 0) { //i % 2 == 1  and i % 2 != 0
				System.out.print(i+" ");
			}

		}
		System.out.println();
		for (int i = 1; i <= 100; i++) { // 1 to 100==> 2,4,6,8...100

			if (i % 2 == 0) {
				System.out.print(i+" ");
			}

		}
		System.out.println();
		for (int i = 1; i <= 100; i++) { // 1 to 100==> 2,4,6,8...100

			if (i % 5 == 0) {
				System.out.print(i+" ");
			}

		}
		
		
		System.out.println();
		for (int i = 1; i <= 100; i++) { // 1 to 100==> 2,4,6,8...100

			if (i % 7 == 0) {
				System.out.print(i+" ");
			}

		}
		
		
	}

}
