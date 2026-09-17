
import java.io.*;
import java.util.*;

public class LearnerArray {
    //q3

    private Learner learnerArr[] = new Learner[150];
    private int size = 0;

    //q3.1
    public LearnerArray() {
        try {
            Scanner myFile = new Scanner(new File("LearnersMarks.txt"));
            myFile.useDelimiter("%|\\n|\\t");
            String fname, mark1s, mark2s, mark3s;
            double mark1, mark2, mark3;
            while (myFile.hasNext()) {
                fname = myFile.next();
                mark1s = myFile.next();
                mark2s = myFile.next();
                mark3s = myFile.next();

                mark1 = Double.parseDouble(mark1s);
                mark2 = Double.parseDouble(mark2s);
                mark3 = Double.parseDouble(mark3s);
                
learnerArr[size] = new Learner (fname , mark1 , mark2 , mark3);
size++;

            }
            myFile.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }
    }
}
