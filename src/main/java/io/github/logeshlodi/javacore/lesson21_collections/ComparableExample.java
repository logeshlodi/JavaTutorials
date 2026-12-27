package io.github.logeshlodi.javacore.lesson21_collections;

import java.util.TreeSet;

class MobilePhone implements Comparable<MobilePhone> {

	String name;
	double price;

	public MobilePhone(String name, double price) {
		this.name = name;
		this.price = price;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int compareTo(MobilePhone phone) {

		if (this.price < phone.price)
			return -1;
		else if (this.price > phone.price)
			return 1;
		else
			return 0;
	}

	// just for nice printing purpose
	public String toString() {
		return "(" + this.getName() + ", " + this.getPrice() + ")";
	}
}

public class ComparableExample {

	public static void main(String[] args) {
		MobilePhone otherPhone = new MobilePhone("Apple iPhone XS", 1000);
		MobilePhone m2 = new MobilePhone("Apple iPhone XR", 799);
		MobilePhone m3 = new MobilePhone("Apple iPhone X", 899);
		MobilePhone m4 = new MobilePhone("Samsung Galaxy s10", 699);
		MobilePhone m5 = new MobilePhone("Samsung Galaxy Note 10", 799);

		TreeSet<MobilePhone> setMobiles = new TreeSet<MobilePhone>();
		setMobiles.add(otherPhone);
		setMobiles.add(m2);
		setMobiles.add(m3);
		setMobiles.add(m4);
		setMobiles.add(m5);

		System.out.println(setMobiles);

	}
}