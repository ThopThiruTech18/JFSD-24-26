package in.versionit.conditionalstatement;

public class FibanacciSeries {
	
	public static void main(String[] args) {
		
		//0,1,1,2,3,5,8,13,21,44,65,109,164,273....
		
		int N = 10;
		int n1 = 0, n2 = 1;

        for (int i = 0; i < N; i++) { 
            // Print the number
            System.out.print(n1 + " ");   
            // Swap
            int n3 = n2 + n1;		
            n1 = n2;    //n1=1,1
            n2 = n3;   //n2=1,3
        }
	}

}
