package io.github.logeshlodi.javacore.practice.arrays;


public class FindMissingNumberInArrayExample {

	public static void main(String[] args) {
		int number;
		int[] arr= {1,2,3,4,5,7};
		number=7;
		int excpted_output=number*((number+1)/2);
		int sum=0;
		for(int i:arr)
		{
			sum=sum+i;
		}
		int result=excpted_output-sum;
		System.out.println("Missing Number is "+result);
		
		
	}

}
