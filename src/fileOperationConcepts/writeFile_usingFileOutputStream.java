package fileOperationConcepts;

import java.io.FileOutputStream;
import java.io.IOException;


public class writeFile_usingFileOutputStream {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		String location ="UsingFileOutputStream.txt";
		String content = "Learn Selenium & TestNG";
		
		//for raw byte information
		FileOutputStream outputSTream = new FileOutputStream(location);
		
		//Byte Conversion for File Content
		byte[] byteconversion = content.getBytes();
		
		outputSTream.write(byteconversion);
		outputSTream.close();
				

	}

}
