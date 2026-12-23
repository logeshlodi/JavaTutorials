package javatutorials.lesson05_thiskeyword;

class CallingVariables {
	Double width, height, depth;

	CallingVariables(double width, double height, double depth) {
		this.width = width;
		this.height = height;
		this.depth = depth;
	}

	public static void main(String[] args) {
		CallingVariables d = new CallingVariables(10, 20, 30);
		System.out.println("width = " + d.width);
		System.out.println("height = " + d.height);
		System.out.println("depth = " + d.depth);
	}
}