package bin;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class CircularLinkedList extends List {

    protected Node head = null;
	protected Node tail = null;
	protected String airDate="to be implemented";
	protected String writer="to be implemented";
	protected String title="to be implemented";
	private CollectTasks myTasks;
	private ArrayList<Node> myMatches;
	private File myFile;

    public CircularLinkedList(File file, CollectTasks listTasks){
		this.parseFile(file);
		this.myTasks = listTasks;
		this.myMatches = findHeads(myTasks.getQuery());
		this.myFile = file;
	}

    public CircularLinkedList(File file) {
    }

    private ArrayList<Node> findHeads(String query) {
    ArrayList<Node> matches = new ArrayList<Node>();
    if (head == null) return matches;

    Node current = head;
    do {
        if (!current.isCharacter && current.txt.toLowerCase().contains(query.toLowerCase())) {
            matches.add(current);
        }
        current = current.next;
    } while (current != head);
    return matches;
}

    class Node{
		private String txt;
		private boolean isCharacter;
		private Node next;
        public Node previous;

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

	//public CircularLinkedList(File file){
	//	this.parseFile(file);
	//}
    

    private String processMatch(Node match, int pre, int post) {
        return ("\n##Instance##" + getPreStr(match, pre) + match.toString().toUpperCase() + getPostStr(match, post) + "\n");
    }

    

    private int getNodeDistance(Node match) {
        int i = 0;
        Node current = head;
        do {
            if (current == match) break;
            current = current.next;
            ++i;
        } while (current != head);
        return i;
    }

    private String getPreStr(Node match, int max) {
        StringBuilder preStr = new StringBuilder();
        Node current = match.previous; // start from the node before the match
        int count = 0;

        while (current != match && count < max) { 
            if (!current.isCharacter) {
                preStr.insert(0, current.toString()); // prepend the word
                count++;
            }
            current = current.previous; // move to the previous node
        }
        return preStr.toString();
    }

    private String getPostStr(Node match, int max) {
        StringBuilder postStr = new StringBuilder();
        Node current = match.next; // start from the node after the match
        int count = 0;

        while (current != match && count < max) { 
            //if (!current.isCharacter) {
                postStr.append(current.toString()); // append the word
                count++;
            }
            current = current.next; // move to the next node
      //  }
        return postStr.toString();
    }
    private String getLastCharacter(Node match, int max, int c) {
        if (match.isCharacter)
            return "";
        Node current = head;
        do {
            if (current.next == match && current.isCharacter)
                return (current.toString() + "...");
            if (current.next == match)
                return getLastCharacter(current, max, c + 1);
            current = current.next;
        } while (current != head);
        return "";
    }

    public void addNode(String sendTxt, boolean isChr) {
        Node newNode = new Node(sendTxt, isChr);
        if (head == null) {
            head = newNode;
            tail = newNode;
            newNode.next = head;
            newNode.previous = tail;
        } else {
            newNode.previous = tail;
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
            head.previous = tail;
        }
    }
   
    public void display() {
        if(head == null) {
            System.out.print("List is empty");
            return;
        }
        System.out.print("Nodes of circular linked list: ");
        Node current = head;
        do {
            System.out.print(current);
            current = current.next;
        } while(current != head); 
    }
    public String toString() {
        String res = "";
        for (int i = 0; i < myMatches.size(); ++i) {
            res = res.concat(processMatch(myMatches.get(i), myTasks.precedingUnitsGet(), myTasks.getUnitsProceeding()));
        }
        return ("\nFile: " + myFile.getAbsolutePath() + "\nTitle: " + myFile.getName() + "\nRelevant Text:" + res);
    }

    public void outputWholeList() {
        if (head == null) {
            System.out.print("List is empty");
            return;
        }
        Node current = head;
        do {
            System.out.print(current);
            current = current.next;
        } while (current != head);
    }

   
}
