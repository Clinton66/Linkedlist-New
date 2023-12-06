package userInput;

public class FormatTools {
	public String underLine(String txt){
		String line = "\n------";
		for(int i = 0; i < txt.length(); i++)
			line+="-";
		return(txt + line);
	}
}
