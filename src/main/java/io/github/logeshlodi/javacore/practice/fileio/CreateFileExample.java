package io.github.logeshlodi.javacore.practice.fileio;

import java.io.File;

public class CreateFileExample {

	public static void main(String[] args) 
	{
		final String fileName="file.txt";
		try {
			File file=new File(fileName);
			if(file.createNewFile())
			{
				System.out.println("Created File");
			}else
			{
				System.out.println("file creation failed");
			}
			
		} catch (Exception e) 
		{
			e.printStackTrace();
		}
		

	}

}
