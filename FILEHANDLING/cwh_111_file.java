package FILEHANDLING;

import java.io.File;
import java.io.IOException;

public class cwh_111_file {
    static void main() throws IOException {
        File myFile = new File("src/FILEHANDLING/cwh111file.txt");
        try{
            myFile.createNewFile();
        }catch (IOException e){
            System.out.println("Unable to create this file ");

            e.printStackTrace();

        }


    }
}
