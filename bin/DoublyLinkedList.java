package bin;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.ArrayList;

public class DoublyLinkedList extends List {

	private Node head = null;
	private Node tail = null;
	private CollectTasks myTasks;
	private ArrayList<Node> myMatches;
	private File myFile;

	public DoublyLinkedList(File file, CollectTasks listTasks){
		this.parseFile(file);
		this.myTasks = listTasks;
		this.myMatches = findHeads(myTasks.getQuery());
		this.myFile = file;
		collectAllMeta(myFile);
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
			lastChar = getLastCharacter(match);
		return ("\n##Instance##" + lastChar + getPreStr(match, pre) + match.toString().toUpperCase() + getPostStr(match, post));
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

	private String getPreStr(Node match, int max){
		String res = "";
		int i = 0;
		Node current = match;
		while(current != null && i < max){
			res = current.toString().concat(res);
			if(!(current.isCharacter))
				++i;
			current = current.prev;
		}
		if(current.isCharacter)
			return res;
		return (getLastCharacter(current) + res);
	}

	private String getLastCharacter(Node match){
		if(match.isCharacter)
			return "";
		Node current = match;
		while(current != null){
			if(current.prev.isCharacter)
				return (current.prev.toString() + "...");
			current = current.prev;
		}
		return "";
	}

	class Node{
		public String txt;
		public boolean isCharacter;
		public Node next;
		public Node prev;

		public Node(String in, boolean isChr) {
			this.isCharacter = isChr;
			this.txt = in;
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
			head.prev = null;
			tail.next = null;
		}
		else {
			tail.next = newNode;
			newNode.prev = tail;
			tail = newNode;
			tail.next = null;
		}
	}

	public String toString(){
		String res = "";
		for(int i = 0; i < myMatches.size(); ++i)
			res = res.concat(processMatch(myMatches.get(i), myTasks.precedingUnitsGet(), myTasks.getUnitsProceeding()));
		return ("\nFile: " + myFile.getAbsolutePath() + "\n" + title + writer + airDate + "\nRelevant Text:" + res);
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
