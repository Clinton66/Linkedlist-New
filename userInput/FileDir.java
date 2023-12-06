package userInput;
import java.io.File;
import java.lang.NullPointerException;
import java.util.Scanner;

public class FileDir extends FormatTools{

	private File dir;
	private File[] opts;
	private File mySel;

	public FileDir(String path){
		try{
			this.dir = new File(path);
		} catch (NullPointerException e) {
			e.printStackTrace();
		}
		System.out.println("getting options...");
		showFiles(dir.listFiles());
		this.mySel = getSelection(opts.length);
		System.out.println("you selected: " + optionFormatter(mySel));
	}

	public File transferSelection(){
		return mySel;
	}

	public File getSelection(int range){
		Scanner getChoice = new Scanner(System.in);
		int choice = 0;
		while(choice == 0 || choice > range){
			choice = getChoice.nextInt();
			if(choice == 0 || choice > range)
				System.out.println("\n\"" + choice + "\" Is an invalid choice, Try again:\n");
		}
		return opts[choice];
	}

 	public void showFiles(File[] files) {
		opts = new File[files.length + 2];
		int i = 0;
		int c = 1;
		while(i<files.length)
			if(files[i].isDirectory()){
				opts[c] = files[i];
				System.out.println(c + optionFormatter(files[i]));
				++i;
				++c;
			}
		System.out.println(c + optionFormatter(dir));
		opts[c] = dir;
		System.out.println("\nPlease select one of the following by pressing the number then hitting Enter:\n");
	}

	private String optionFormatter(File fileLoc){
		String str1 = (" -> Dir: " + fileLoc.getName());
		String str2 = ("\n\tPath:" + fileLoc.getAbsolutePath());
		return (str1 + underLine(str2));
	}
}
