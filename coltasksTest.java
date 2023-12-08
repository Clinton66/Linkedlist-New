import bin.*;
import java.util.Scanner;
import java.io.File;

public class coltasksTest{
	public static void main(String[] args){
		CollectTasks getTasks = new CollectTasks();
		FileDir test = new FileDir("transcripts");
		File myDir = test.transferSelection();
	//	System.out.println("searchType:" + getTasks.getSearchType());
		System.out.println("contextType: " + getTasks.getContextType());
		System.out.println("listType: " + getTasks.getListType());
		System.out.println("proceeding units: " + getTasks.getUnitsProceeding());
		System.out.println("preceding units: " + getTasks.precedingUnitsGet());
		System.out.println("query: " + getTasks.getQuery());
	//	System.out.println("maxDistance: " + getTasks.getMaxDistance());
	}
}/*

	public String getContextType(){
		return (this.contextType);
	}
	public String getSearchType(){
		return (this.searchType);
	}
	public String getListType(){
		return (this.listType);
	}
	public int getUnitsProceeding(){
		return this.contextNumPro;
	}
	public int precedingUnitsGet(){
		return this.preContextNum;
	}
*/
