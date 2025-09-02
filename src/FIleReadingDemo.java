import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

public class FIleReadingDemo {

	public static void main(String[] args) {

		
		try {
			FileReader fis = new FileReader("abc.txt");
			BufferedReader br = new BufferedReader(fis);
			String line;

			try {
				while ((line = br.readLine()) != null) {
					System.out.println(line);
				}
			} catch (IOException e) {
				System.out.println(e);
			} finally {
				// Ensure BufferedReader is closed properly
				try {
					br.close();
				} catch (IOException e) {
					System.out.println("Error closing file: " + e.getMessage());
				}
			}
		} catch (FileNotFoundException e) {
			System.out.println("File not found: " + e.getMessage());
		}
	}
}
