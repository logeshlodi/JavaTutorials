package fileOperationConcepts;

import java.io.FileWriter;
import java.io.IOException;

public class writeFile_usingFileWriter {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		String location ="UsingFileWriter.txt";
		String content = "Learning Java is Simple!";
		
		//Performance is Poor in File Writer so prefer Buffered Writer
		FileWriter fileWriter = new FileWriter(location);
		fileWriter.write(content);
		
		fileWriter.close();
				

	}

}
