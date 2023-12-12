package bin;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class CircularLinkedList extends List {

    protected Node head = null;
	protected Node tail = null;
	protected String airDate="to be implemented";
	protected String writer="to be implemented";
	protected String title="to be implemented";
    
    class Node{
		private String txt;
		private boolean isCharacter;
		private Node next;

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

	public CircularLinkedList(File file){
		this.parseFile(file);
	}

    
    public void addNode(String sendTxt, boolean isChr) {
        Node newNode = new Node(sendTxt, isChr);
        if(head == null) {
            head = newNode;
            tail = newNode;
            newNode.next = head; 
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head; 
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

   
}
