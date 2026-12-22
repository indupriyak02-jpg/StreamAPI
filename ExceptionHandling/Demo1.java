package ExceptionHandling;
import java.io.*;
public class Demo1 {
	public static void main(String[] args) {
		try {
			FileReader file=new FileReader("student.txt");
			System.out.println("file open by Indu");
			file.close();
		}
		catch(IOException e) {
			System.out.println(e.getMessage());
		}
	}
	

}
