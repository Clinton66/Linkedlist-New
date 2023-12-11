import bin.*;
import java.io.File;

public class CircularLinkedListTest {
    public static void main(String[] args) {
        CollectTasks getTasks = new CollectTasks(); // Collecting user input for tasks
        FileDir getDirChoice = new FileDir("transcripts"); // User input to select search directory
        File mySearchDir = getDirChoice.transferSelection(); // For clarity
        DirForMatches prefilterDir = new DirForMatches(mySearchDir, getTasks); // Prefiltering directories
        File[] prefilteredFiles = prefilterDir.getPossibleMatches(); // Getting possible matches

        // Processing the first two prefiltered files with CircularLinkedList
        for (int i = 0; i < 2; ++i) {
            CircularLinkedList test = new CircularLinkedList(prefilteredFiles[i]);
            test.display();
        }

        // Additional logic (if any) for processing with CircularLinkedList
        // ...
    }
}
