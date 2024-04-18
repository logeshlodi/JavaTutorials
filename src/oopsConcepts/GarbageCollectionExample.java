package oopsConcepts;

public class GarbageCollectionExample {

	public static void main(String args[]) {
		/*
		 * Here we are intentionally assigning a null value to a reference so that the
		 * object becomes non reachable
		 */
		GarbageCollectionExample obj = new GarbageCollectionExample();
		obj = null;

		/*
		 * Here we are intentionally assigning reference a to the another reference b to
		 * make the object referenced by b unusable.
		 */
		GarbageCollectionExample a = new GarbageCollectionExample();
		GarbageCollectionExample b = new GarbageCollectionExample();
		b = a;
		System.gc();
	}

	protected void finalize() throws Throwable {
		System.out.println("Garbage collection is performed by JVM");
	}
}