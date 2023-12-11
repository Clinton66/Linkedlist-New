import bin.*;
import java.io.File;

public class CircularLinkedListTest {
    public static void main(String[] args) {
        CollectTasks getTasks = new CollectTasks(); 
        FileDir getDirChoice = new FileDir("transcripts"); 
        File mySearchDir = getDirChoice.transferSelection(); 
        DirForMatches prefilterDir = new DirForMatches(mySearchDir, getTasks); 
        File[] prefilteredFiles = prefilterDir.getPossibleMatches(); 

        // Processing the first two prefiltered files with CircularLinkedList
        for (int i = 0; i < 2; ++i) {
            CircularLinkedList test = new CircularLinkedList(prefilteredFiles[i]);
            test.display();
        }

       
    }
}
