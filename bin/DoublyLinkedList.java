package bin;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;


public class DoublyLinkedList extends List{
    
    //Represent the head and tail of the singly linked list
	protected Node head = null;
	protected Node tail = null;
	protected String airDate= "to be implemented";
	protected String writer= "to be implemented";
	protected String title= "to be implemented";


	class Node{
		private String text;
		private boolean isCharacter;
        private Node prev;  // refrences to the previous node 
		private Node next;  // refrences to the next node

		public Node(String in, boolean isCharacter) {
			this.isCharacter = isCharacter;
			this.text = in;
            this.prev = null;
		  	this.next = null;
		}

		public String toString(){
			if(isCharacter)
				return ("\n" + text + ": ");
			return (text + " ");
		}

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public boolean isIsCharacter() {
            return isCharacter;
        }

        public void setIsCharacter(boolean isCharacter) {
            this.isCharacter = isCharacter;
        }

        public Node getPrev() {
            return prev;
        }

        public void setPrev(Node prev) {
            this.prev = prev;
        }
        public Node getNext() {
            return next;
        }

        public void setNext(Node next) {
            this.next = next;
        }
    
	}

	public DoublyLinkedList(File file){
		this.parseFile(file);
	}
	
	public void addNode(String sendText, boolean isChr) {
		//Createnew node
		Node newNode = new Node(sendText, isChr);
		if(head == null) {
			head = newNode;
			tail = newNode;
		} else {
			newNode.setPrev(tail);
			tail.setNext(newNode);
			tail = newNode;
		}
	}
    
	public void display() {
	//Node current will point to head
	Node current = head;
    if(head == null) {
		 System.out.print("List is empty");
		 return;
	}
	System.out.print("Nodes of doubly linked list: ");
	while(current != null) {
		 //Prints each node by incrementing pointer
		 System.out.print(current);
		 current = current.getNext();
		}
	}
}
