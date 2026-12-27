package io.github.logeshlodi.javacore.practice.fileio;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Scanner;

public class CreateFileWriteContentsExample {

	public static void main(String[] args) {
		final String fileName="file";
		try {
			File file=new File(fileName);
			if(file.exists()==false)
			{
				if(file.createNewFile())
				{
					System.out.println("Created File Succesfully");
				}else
					System.out.println("file Creation failed");
			}
			String text;
			Scanner scanner=new Scanner(System.in);
			System.out.println("Writing a content to file!!!!");
			text=scanner.nextLine();
			FileOutputStream outputStream=new FileOutputStream(file);
			outputStream.write(text.getBytes());
			outputStream.flush();
			outputStream.close();
			System.out.println("file saved");
			
		} catch (Exception e) {
			System.out.println("oj");
		}
	}

}
