import bin.*;
import java.io.File;

public class dirformatchesTest{
	public static void main(String[] args){
		CollectTasks getTasks = new CollectTasks();
		FileDir test = new FileDir("transcripts");
		File myDir = test.transferSelection();
		DirForMatches possibleFiles = new DirForMatches(myDir, getTasks);
		File[] pFiles = possibleFiles.getPossibleMatches();
		for(int i = 0; i < pFiles.length; ++i)
			System.out.println(pFiles[i].getName());
	}
}
