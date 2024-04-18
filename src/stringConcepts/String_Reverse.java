package stringConcepts;

public class String_Reverse {

	//Customize Way -> Method 1
	public void reverseString(String givenString){

		int length=givenString.length();
		String reversed="";
		for(int i=length-1;i>=0;i--){
			reversed=reversed+givenString.charAt(i);	
		}
		System.out.println("Reversed String is : "+ reversed);

	}

	//Using StringBuffer -> Method 2
	public void usingBuffer(String givenString){

		StringBuffer buffer= new StringBuffer();
		buffer.append(givenString);

		String reversed="";

		reversed=buffer.reverse().toString();
		System.out.println("Reversed String is : "+ reversed);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String_Reverse aString= new String_Reverse();
		aString.reverseString("Logesh Lodi");
		aString.usingBuffer("Logesh Lodi");
		
	}

}