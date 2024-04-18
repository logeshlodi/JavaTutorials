package fileOperationConcepts;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class writeFile_usingPathClass {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		String location ="UsingPath.txt";
		String content = "Learning is Fun if it is in proper way";
		
		Path path = Paths.get(location);
		Files.write(path, content.getBytes());

	}

}
