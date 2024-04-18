package fileOperationConcepts;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class writeFile_usingBufferedWriter {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		String location ="UsingBufferedWriter.txt";
		String content = "Winter is Coming!!!";
		
		//Buffered Writer is Good to use
		FileWriter fileWriter = new FileWriter(location);
		BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
		
		bufferedWriter.write(content);
		bufferedWriter.close();
		
		
	}

}
