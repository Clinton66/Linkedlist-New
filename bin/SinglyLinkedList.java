package bin;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.ArrayList;

public class SinglyLinkedList extends List{

	//Represent the head and tail of the singly linked list
	protected Node head = null;
	protected Node tail = null;
	protected String airDate="to be implemented";
	protected String writer="to be implemented";
	protected String title;
	private CollectTasks myTasks;
	private ArrayList<Node> myMatches;
	private File myFile;

	public SinglyLinkedList(File file, CollectTasks listTasks){
		this.parseFile(file);
		this.myTasks = listTasks;
		this.myMatches = findHeads(myTasks.getQuery());
		this.myFile = file;
	}

	private ArrayList<Node> findHeads(String query){
		ArrayList<Node> matches = new ArrayList<Node>();
		Node current = head;
		while(current != null) {
			if(!(current.isCharacter))
				if(current.txt.toLowerCase().contains(query.toLowerCase()))
					matches.add(current);
			current = current.next;
		}
		return matches;
	}

	private String processMatch(Node match, int pre, int post){
		String lastChar = "";
		if(pre == 0)
			lastChar = getLastCharacter(match, getNodeDistance(match), 0);
		return ("\n##Instance##" + lastChar + getPreStr(match, pre, 0) + match.toString().toUpperCase() + getPostStr(match, post) + "\n");
	}

	private String getPostStr(Node match, int max){
		String res = "";
		int i = 0;
		Node current = match.next;
		while(current != null && i < max){
			res = res.concat(current.toString());
			if(!(current.isCharacter))
				++i;
			current = current.next;
		}
		if(current.next.isCharacter)
			return res;
		return (res + "...\n");
	}

	private int getNodeDistance(Node match){
		int i = 0;
		Node current = head;
		while(current != null && current != match){
			current = current.next;
			++i;
		}
		return i;
	}

	private String getPreStr(Node match, int max, int c){
		Node current = head;
		while(current != null && current != match && c < max){
			if(current.next == match){
				if (!(current.isCharacter))
					++c;
				return (getPreStr(current, max, c).concat(current.toString()));
			}
			current = current.next;
		}
		if(c==max && !(current.isCharacter))
			return (getLastCharacter(match, getNodeDistance(match), 0).concat(current.toString()));
		return (current.toString());
	}

	private String getLastCharacter(Node match, int max, int c){
		if(match.isCharacter)
			return "";
		Node current = head;
		while(current != null && current != match && c < max){
			if(current.next == match && current.isCharacter)
				return (current.toString() + "...");
			if(current.next == match)
				return getLastCharacter(current, max, c+1);
			current = current.next;
		}
		return "";
	}

	class Node{
		public String txt;
		public boolean isCharacter;
		public Node next;

		public Node(String in, boolean isChr) {
			this.isCharacter = isChr;
			this.txt = in;
		  	this.next = null;
		}

		public String toString(){
			if(isCharacter)
				return ("\n" + txt + ": ");
			return (txt + " ");
		}
	}

	public void addNode(String sendTxt, boolean isChr) {
		Node newNode = new Node(sendTxt, isChr);
		if(head == null) {
			head = newNode;
			tail = newNode;
		}
		else {
			tail.next = newNode;
			tail = newNode;
		}
	}


	public String toString(){
		String res = "";
		for(int i = 0; i < myMatches.size(); ++i)
			res = res.concat(processMatch(myMatches.get(i), myTasks.precedingUnitsGet(), myTasks.getUnitsProceeding()));
		return ("\nFile: " + myFile.getAbsolutePath() + "\nTitle: " + myFile.getName() + "\nRelevant Text:" + res);
	}

	public void outputWholeList() {
	Node current = head;

	if(head == null) {
		 System.out.print("List is empty");
		 return;
	}
	System.out.print("Nodes of singly linked list: ");
	while(current != null) {
		 System.out.print(current);
		 current = current.next;
		}
	}
}
