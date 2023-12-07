package userInput;
import java.util.Scanner;

public class CollectTasks extends FormatTools{
//single words, phrases, and non-contiguous words
//singly, doubly, circular
//show runtime?

	private String searchType;	//single, phrase, or non-contiguous words
	private String listType;	//singly, doubly, or circular
	private String contextType;	//if the context will go by words or by lines e.g by lines, words, or character lines
	private String query;
	private String Notes = ("Welcome to the Interactive menu - please see the following notes/explanations in order for the program to function properly\n\tQuery: Enter the word/phrase/disconnected words you're looking for\n\tList Type: This option selects the type of linked list that will be used for building the output string\n\tSearch Type: This options selects the type of search, a single indicates one word (ex:Bob), a phrase indicates multiple words that are next to each other within the text (ex: Bob Sacamano), and disconnected indicates multiple words that may not appear directly next to each other in the text (ex Bob party going) will use space as a delimiter and will look for bob,party,going.\n\tContext Type: This options selects the type/scope of context. Wether you'd like it more granular e.g word by word, line by line, or dialogue block by dialogue block.");
					//Would the user like to see the runtime? It should show runtime by default no need to flood questions
	private int preContextNum;	//preceeding amount contextType
	private int contextNumPro;	//proceeding amount of contextType naming convention is like this so it doesn't get confused

	public CollectTasks(){
		String[] listTypeArr = {"null","singly", "doubly", "circular"};
		String[] searchTypeArr = {"null","single","phrase","disconnected"};
		String[] contextTypeArr = {"null", "words", "lines", "blocks"};
		System.out.println(Notes);
		Scanner in = new Scanner(System.in);
		System.out.println("Enter Query:");
		this.query = in.nextLine();
		System.out.println("Enter Linkedlist implementation:");
		this.listType = getSelFromStrArr(listTypeArr);
		System.out.println("Enter search type:");
		this.searchType = getSelFromStrArr(searchTypeArr);
		System.out.println("Enter context type:");
		this.contextType = getSelFromStrArr(contextTypeArr);
		getNumContexts();
	}

	public void getNumContexts(){
		System.out.print("Enter desired units of preceding " + getContextType() + ": ");
		this.preContextNum = getNumSel();
		System.out.print("Enter desired units of proceeding " + getContextType() + ": ");
		this.contextNumPro = getNumSel();
		if(preContextNum < 1 && contextNumPro < 1){
			System.out.println("Need at least 1 context unit - try Again:");
			getNumContexts();
		}
	}

	public String getSelFromStrArr(String[] choices){
		Scanner in = new Scanner(System.in);
		for(int i = 1; i < choices.length; ++i)
			System.out.println(underLine(prePendNum(i, choices[i])));
		int sel = 0;
		while(sel < 1 || sel >= choices.length){
			sel = in.nextInt();
			rangeCheck(0, choices.length, sel);
		}
		return choices[sel];
	}

	public int getNumSel(){
		Scanner in = new Scanner(System.in);
		int sel = -1;
		while(sel<0){
			sel = in.nextInt();
			rangeCheck(0, 99, sel);
		}
		return sel;
	}

	public String getQuery(){
		return (this.query);
	}
	public String getContextType(){
		return (this.contextType);
	}
	public String getSearchType(){
		return (this.searchType);
	}
	public String getListType(){
		return (this.listType);
	}
	public int getUnitsProceeding(){
		return this.contextNumPro;
	}
	public int precedingUnitsGet(){
		return this.preContextNum;
	}
}
