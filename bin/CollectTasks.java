package bin;
import java.util.Scanner;

public class CollectTasks extends FormatTools{
//single words, phrases, and non-contiguous words
//singly, doubly, circular
//show runtime?

	//private String searchType;	//single, phrase, or non-contiguous words
	private String listType;	//singly, doubly, or circular
	private String contextType;	//if the context will go by words or by lines e.g by lines, words, or character lines
	private String query;
	private String Notes = ("Welcome to the Interactive menu - please see the following notes:\n\n\tQuery:\n\t\tEnter the word/phrase you're looking for\n\n\tList Type:\n\t\tThis option selects the type of linked list that will be used for building the output string\n\n\tContext Type:\n\t\tThis options selects the type/scope of context. Wether you'd like it more granular e.g word by word, line by line, or dialogue block by dialogue block.");
					//Would the user like to see the runtime? It should show runtime by default no need to flood questions
	private int preContextNum;	//preceeding amount contextType
	private int contextNumPro;	//proceeding amount of contextType naming convention is like this so it doesn't get confused
	//private int maxDistance;OPITON REMOVED

	public CollectTasks(){
		String[] listTypeArr = {"null","singly", "doubly", "circular"};
	//	String[] searchTypeArr = {"null","single","phrase","disconnected"};OPTION REMOVED>>>
		String[] contextTypeArr = {"null", "words", "lines", "blocks"};
		System.out.println(Notes);
		Scanner in = new Scanner(System.in);
		System.out.println("Enter Query:");
		this.query = in.nextLine();
		System.out.println("Enter Linkedlist implementation:");
		this.listType = getSelFromStrArr(listTypeArr);
//		System.out.println("Enter search type:");OPTION REMOVED>>>
//		this.searchType = getSelFromStrArr(searchTypeArr);OPTION REMOVED>>>
		System.out.println("Enter context type:");
		this.contextType = getSelFromStrArr(contextTypeArr);
	//	this.maxDistance = -1;OPTION REMOVED>>>
	//	if(searchType.equals("disconnected")){OPTION REMOVED>>>
	//		System.out.println("Enter max distance between first and last " + contextType + ":");OPTION REMOVED>>>
	//		this.maxDistance = getNumSel(1,99);OPTION REMOVED>>>
	//	}OPTION REMOVED>>>
		getNumContexts();
	}

	public void getNumContexts(){
		System.out.print("Enter desired units of preceding " + getContextType() + ": ");
		this.preContextNum = getNumSel(0,99);
		System.out.print("Enter desired units of proceeding " + getContextType() + ": ");
		this.contextNumPro = getNumSel(0,99);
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
			rangeCheck(1, choices.length, sel);
		}
		return choices[sel];
	}

	public int getNumSel(int min, int max){
		Scanner in = new Scanner(System.in);
		int sel = -1;
		while(sel<min || sel>max){
			sel = in.nextInt();
			rangeCheck(min, max, sel);
		}
		return sel;
	}

	public String getQuery(){
		return (this.query);
	}
	public String getContextType(){
		return (this.contextType);
	}
//	public String getSearchType(){
//		return (this.searchType);
//	}
	public String getListType(){
		return (this.listType);
	}
	public int getUnitsProceeding(){
		return this.contextNumPro;
	}
	public int precedingUnitsGet(){
		return this.preContextNum;
	}
//	public int getMaxDistance(){
//		return this.maxDistance;
//	}
}
