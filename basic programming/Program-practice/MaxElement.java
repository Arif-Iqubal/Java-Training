import java.util.Scanner;

class MaxElement{
	
	public static void main (String[] args){
		
		Scanner input = new Scanner (System.in);
		
		System.out.println("Enter the 5 different values of array : ");
		 int a[] = new int[5];
		 int max = Integer.MIN_VALUE;
		 for(int i =0; i<5;i++){
			 
			 a[i] = input.nextInt();
			 if(a[i]> max) max = a[i];
			 
			 
		 }
		 System.out.println("The maximum value of array is : " + max);
		 
		
		
	}
	
	
	
}