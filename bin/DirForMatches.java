package bin;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;


public class DirForMatches{

	private File[] matchedFiles;
	private int maxFiles;
	private int classI;
	private String myQuery;


	public DirForMatches(File dir, CollectTasks myTasks){
		this.myQuery = myTasks.getQuery();
		this.maxFiles = 1000;
		this.matchedFiles = new File[maxFiles];
		this.classI = 0;
		parseDir(dir.listFiles());
		cleanMatchedFileArr();
	} // constructor for phrases and onewords
	/*public DirForMatches(File dir, CollectTasks myTasks, int maxDistance){
	}*/
	// constructor for disconnected seach type, overloaded with int maxDistance
	public File[] getPossibleMatches(){
		return matchedFiles;
	}

	private void parseDir(File[] _dir){
		int i = 0;
		while(i<_dir.length)
			if(_dir[i].isDirectory()){
				parseDir(_dir[i].listFiles());
				++i;
			} else {
				if(scan(_dir[i], myQuery.toLowerCase())){
					matchedFiles[classI] = _dir[i];
					++classI;
				}
				++i;
			}
	}
	public void cleanMatchedFileArr(){
		File[] tmp = new File[classI];
		for(int i = 0; i < tmp.length; i++)
			tmp[i] = matchedFiles[i];
		matchedFiles = tmp;
	}

	private boolean scan(File src, String tmpQ){
		try{
			Scanner fileIn = new Scanner(src);
			while(fileIn.hasNextLine()){
				String snippet = fileIn.nextLine();
				if(snippet.toLowerCase().contains(tmpQ))
					return true;
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return false;
	}
}
