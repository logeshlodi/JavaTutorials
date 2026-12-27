package io.github.logeshlodi.javacore.lesson27_programs;

public class TrianglePatternExample {

	public void printStarTriangle(){
		int rows= 5;
		for(int i=1;i<=rows;i++){
			for(int j=1; j<=i;j++){
				System.out.print("* ");
			}
			System.out.println();
		}		
	}
	
	public void printInvertedStar(){
		int rows=5;
		
		for(int i=rows;i>=1;i--){
			for(int j=1;j<=i;j++){ // fixed: started at 0 and printed one star too many
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	
	public void printNumberTriangle(){
		
		int rows=5;
		
		for(int i=1;i<=rows;i++){
			for(int j=1;j<=i;j++){
				System.out.print(j+" ");
			}
			System.out.println();
		}
		
	}
	
	public void printInvertedNumber(){
		int rows=5;
		
		for(int i=rows;i>=1;i--){
			for(int j=1;j<=i;j++){
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TrianglePatternExample pattern= new TrianglePatternExample();
		pattern.printStarTriangle();
		pattern.printInvertedStar();
		pattern.printNumberTriangle();
		pattern.printInvertedNumber();
	}

}
