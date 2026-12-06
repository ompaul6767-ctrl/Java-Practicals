package Practical;

import java.io.*;

public class demo {
    public static void main(String[] args) {
        String fileName = "demo.txt";

        try {
          
            File file = new File(fileName);

            if (file.createNewFile()) {
                System.out.println("File Created Successfully");
            } else {
                System.out.println("File Already Exists");
            }

          
            FileWriter writer = new FileWriter(fileName);
            writer.write("Java Programming Lab\n");
            writer.write("Practical No.11\n");
            writer.close();

          
            FileReader reader = new FileReader(fileName);
            int ch;

            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }

            reader.close();

        
            FileWriter append = new FileWriter(fileName, true);
            append.write("Java");
            append.close();

            if (file.delete()) {
                System.out.println("\nFile Deleted Successfully");
            } else {
                System.out.println("\nFile Cannot Be Deleted");
            }

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}