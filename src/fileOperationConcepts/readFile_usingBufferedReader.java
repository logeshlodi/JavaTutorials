package fileOperationConcepts;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class readFile_usingBufferedReader {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		String location ="UsingBufferedWriter.txt";
		
		FileReader fileReader = new FileReader(location);
		
		BufferedReader bufferedReader = new BufferedReader(fileReader);
		
		//String currentLine = bufferedReader.readLine(); // --> Read First Line only
		
		String currentLine;
		
		while ((currentLine = bufferedReader.readLine()) != null) {
			System.out.println(currentLine);
		}
		
		
		bufferedReader.close();

	}

}
