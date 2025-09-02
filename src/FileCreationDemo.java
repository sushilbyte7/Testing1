import java.io.File;
import java.io.IOException;

public class FileCreationDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File f = new File("abc.txt");
		try {
		if(f.createNewFile()) {
			System.out.println("File created successfully"+f.getName());
		}
		else {
			System.out.println("File already exists");
		}

	}
	catch(IOException e) {
		System.out.println(e);
	}
	}
	}


