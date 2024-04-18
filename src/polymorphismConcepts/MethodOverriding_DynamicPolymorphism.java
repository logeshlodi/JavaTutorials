package polymorphismConcepts;

class Animal {
	public void displayInfo() {
		System.out.println("I am an animal.");
	}
}

class Dog extends Animal {
	public void displayInfo() {
		super.displayInfo();
		System.out.println("I am a dog.");
	}
}

class MethodOverriding_DynamicPolymorphism {
	
	public static void main(String[] args) {
		Dog d1 = new Dog();
		Animal d2 = new Animal();
		Animal d3 = new Dog();
		
		d1.displayInfo();
		d2.displayInfo();
		d3.displayInfo();
	}
}
