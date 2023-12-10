package bin;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class SinglyLinkedList extends List{

	//Represent the head and tail of the singly linked list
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

	public SinglyLinkedList(File file){
		try{
			Scanner fileIn = new Scanner(file);
			while(fileIn.hasNextLine()){
				String snippet = fileIn.nextLine();
				if(isCharacterName(snippet))
					addNode(snippet.trim(), true);
				else{
					snippet = snippet.replaceAll("^\\s+", "");
					String[] tmp = snippet.split(" ");
					for(int i = 0; i < tmp.length; ++i)
						if(!(tmp[i].equals("\n")))
							addNode(tmp[i], false);
				}
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}
	//addNode() will add a new node to the list
	public void addNode(String sendTxt, boolean isChr) {
		//Create a new node
		Node newNode = new Node(sendTxt, isChr);
		//Checks if the list is empty
		if(head == null) {
			//If list is empty, both head and tail will point to new node
			head = newNode;
			tail = newNode;
		}
		else {
			//newNode will be added after tail such that tail's next will point to newNode
			tail.next = newNode;
			//newNode will become new tail of the list
			tail = newNode;
		}
	}


	/*public String toString(){
		Node current = head;
		String res = "";
		while(current != null) {
			res = res.concat(current.toString());
			current = current.next;
		}
		res = res.concat("\ntest");
		return res;
	}*/
	//display() will display all the nodes present in the list
	public void display() {
	//Node current will point to head
	Node current = head;

	if(head == null) {
		 System.out.print("List is empty");
		 return;
	}
	System.out.print("Nodes of singly linked list: ");
	while(current != null) {
		 //Prints each node by incrementing pointer
		 System.out.print(current);
		 current = current.next;
		}
	}
}
