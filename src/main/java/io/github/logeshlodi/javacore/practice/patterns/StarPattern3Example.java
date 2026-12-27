package io.github.logeshlodi.javacore.practice.patterns;

public class StarPattern3Example {

			public static void main(String[] args) {
				for(int i=1;i<=5;i++)
				{
					for(int j=5;j>=i;j--)
					{
						System.out.print("*");
					}
				System.out.println();
				}
			}
// Fixed in 2026: three extra closing braces stopped the build.
}
