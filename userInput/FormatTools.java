package userInput;

public class FormatTools {
	public String underLine(String txt){
		String line = "\n------";
		for(int i = 0; i < txt.length(); i++)
			line+="-";
		return(txt + line);
	}
	public String prePendNum(int num, String txt) {
		return ( num + ": " + txt);
	}
	public void rangeCheck(int min, int max, int sel){
		if(sel < min || sel >= max)
			System.out.println(prePendNum(sel, "Invalid Selection:Try Again!(" + min + "><" + max + ")\n"));
	}
}
