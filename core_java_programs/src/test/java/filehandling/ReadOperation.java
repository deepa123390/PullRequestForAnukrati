package filehandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import org.testng.annotations.Test;

public class ReadOperation {
	@Test
	public void createFile() throws IOException {
		File f1=new File("C:\\Users\\preet\\OneDrive\\Documents\\New folder\\abc.text");
	System.out.println(f1.exists());
	System.out.println(f1.getName());

}
	@Test
	public void writeUsingFileWriter_test() throws IOException {
		File f1=new File("C:\\Users\\preet\\OneDrive\\Documents\\New folder\\abc.text");
		try 
		(FileWriter fw=new FileWriter(f1,true);)
		{
		fw.write("hello"+"\n");
		fw.write(65);
	}catch(Exception e) {
		System.out.println(e.getMessage());
	}
		System.out.println("program ends");
	
}
	@Test
	public void readFromFileReader() throws FileNotFoundException, IOException {
		File f1=new File("C:\\Users\\preet\\OneDrive\\Documents\\New folder\\abc.text");
		try(FileReader fr=new FileReader(f1)){
		int x=	fr.read();
		while(x!=-1) {
			System.out.print((char)x+" ");
			x=fr.read();
			}
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}