import bin.*;
import java.io.File;

public class SinglyLinkedTest{
	public static void main(String[] args){
		CollectTasks getTasks = new CollectTasks(); //collecting user input for tasks
		FileDir getDirChoice = new FileDir("transcripts");//user input to select search directory, currently it is just set to the provided one but can be changed
		File mySearchDir = getDirChoice.transferSelection();//for clarity
		DirForMatches prefilterDir = new DirForMatches(mySearchDir, getTasks);//sending selected directory with selected choices to undergo a "prefilter" any files with no chance at a match
		File[] prefilteredFiles = prefilterDir.getPossibleMatches();//for clarity, gets the files that contain the queried phrase
		for(int i = 0; i < 10; ++i){
			SinglyLinkedList test = new SinglyLinkedList(prefilteredFiles[i], getTasks);
			System.out.print(test);
		}
		//switch that sends the "prefiltered files" to a respective factory to process them into chosen list type
		/*switch(getTasks.getListType())
		  	singly)
				->start javastopwatch
				->build chosen linked lists
				->parse the linked lists using your own algorithm and method
				->end javastopwatch
				->inject runtime into output
				->output either using shared or your own method

			doubly)
				->same
			circular)
				->same*/
	}
}
