package userInput;
import java.util.Scanner;

public class CollectProcesses extends FormatTools{
//single words, phrases, and non-contiguous words
//singly, doubly, circular
//show runtime?

	private String searchType;	//single, phrase, or non-contiguous words
	private String listType;	//singly, doubly, or circular
	private String contextType;	//if the context will go by words or by lines e.g by lines, words, or character lines
	private boolean showRuntime;	//Would the user like to see the runtime?
	private int preContextNum;	//preceeding amount contextType
	private int contextNumPro;	//proceeding amount of contextType naming convention is like this so it doesn't get confused

	public CollectProcesses(){
		Scanner in = new Scanner(System.in);
		String[] searchTypeArr = {"null","Single Word","Phrase","Disconnected Phrase"};
		String[] listTypeArr = {"null","Singly Linked", "Doubly linked", "Circular"};
		String[] contextType = {"null", "words", "lines", "Character Lines"};

	}

	public String getSelFromStrArr(String[] choices){

	}


}
