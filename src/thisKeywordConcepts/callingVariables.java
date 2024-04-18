package thisKeywordConcepts;

class callingVariables {
	Double width, height, depth;

	callingVariables(double width, double height, double depth) {
		this.width = width;
		this.height = height;
		this.depth = depth;
	}

	public static void main(String[] args) {
		callingVariables d = new callingVariables(10, 20, 30);
		System.out.println("width = " + d.width);
		System.out.println("height = " + d.height);
		System.out.println("depth = " + d.depth);
	}
}