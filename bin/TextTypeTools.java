package bin;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class TextTypeTools{
	
	public boolean isCharacterName(String src){
		Pattern a = Pattern.compile("\\s*[A-Z0-9]*\\s\\s*");
		Matcher b = a.matcher(src);
		if(b.matches())
			return true;
		return false;
	}	
}
