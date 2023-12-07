import userInput.*;
import java.util.Scanner;
import java.io.File;

public class filedirTest{
	public static void main(String[] args){
		FileDir test = new FileDir("transcripts");
		File myDir = test.transferSelection();
	}
}
