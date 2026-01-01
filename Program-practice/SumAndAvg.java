import java.util.Scanner;

class SumAndAvg{
	
	public static void main (String[] args){
		
		Scanner input = new Scanner (System.in);
		
		System.out.println("Enter the 2*2 different values of array : ");
		 int a[][] = new int[2][2];
		 int sum = 0;
		 for(int i =0; i<2;i++){
			 for(int j =0; j<2;j++){
			 
			 a[i][j] = input.nextInt();
			 sum += a[i][j];
			 }
			 
		 }
		 int avg = sum/4;
		 System.out.println("The sum and avg of array is : " + sum + " and " + avg);
		 
		
		
	}
	
	
	
}