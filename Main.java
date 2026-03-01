
////////////////////////////////////////////////////////////////////
//
// Author: Me
//
////////////////////////////////////////////////////////////////////
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Main {
  public static void main(String[] args) throws IOException {
    FileWriter writer = new FileWriter("OutputFile.txt");
    ArrayList<String> lineList = new ArrayList<String>();
    try {
      File inputFile = new File("InputFile.txt");
      Scanner input = new Scanner(inputFile);
      while (input.hasNextLine()) {
        String data = input.nextLine();
        lineList.add(data);
      }
      input.close();
    } catch (FileNotFoundException e) {
      System.out.println("fuck");
    }
    Collections.sort(lineList);
    for(int i = 0; i < lineList.size(); ++i)
    {
      writer.write(lineList.get(i) + "\n");
    }
    writer.close();
    System.out.println("Done.");
  }
}
