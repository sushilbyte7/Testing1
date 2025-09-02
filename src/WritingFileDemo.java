import java.io.File;
import java.io.FileWriter;

public class WritingFileDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File f = new File("abc.txt");
		try {
		FileWriter fos = new FileWriter(f);
		fos.write("hello, i am doing file operations \ni am writing to a file");
		System.out.println("Data entered successfully");
		fos.close();

	}
		catch(Exception e) {
		System.out.println(e);
	}
	}

}
