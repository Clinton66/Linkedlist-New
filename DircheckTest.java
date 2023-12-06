import userInput.*;
import java.util.Scanner;
import java.io.File;

public class DircheckTest{
	public static void main(String[] args){
		FileDir test = new FileDir("transcripts");
		File myDir = test.transferSelection();
	}
}
