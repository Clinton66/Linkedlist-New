package bin;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public abstract class List implements TextTypeTools{

	protected Node head = null;
	protected Node tail = null;
	protected String airDate="to be implemented";
	protected String writer="to be implemented";
	protected String title="to be implemented";


	class Node{
		public boolean isCharacter;
		public boolean txt;

		public String toString(){
			if(isCharacter)
				return ("\n" + txt + ": ");
			return (txt + " ");
		}
	}

	public void parseFile(File file){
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

	public boolean isCharacterName(String src){
		Pattern a = Pattern.compile("^\\s*([A-Z]+)$");		//("\\s*[A-Z0-9]*");
		Matcher b = a.matcher(src);
		return b.matches();
	}

	public void addNode(String sendTxt, boolean isChr) {

	}


	/*public String toString(){ not yet implemented
		Node current = head;
		String res = "";
		while(current != null) {
			res = res.concat(current.toString());
			current = current.next;
		}
		res = res.concat("\ntest");
		return res;
	}*/
}
