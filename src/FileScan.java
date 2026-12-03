import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileScan
{
    public static void main(String[] args)
    {
        File selectedFile;

        // Check for command line argument
        if(args.length > 0)
        {
            selectedFile = new File(args[0]);

            if(!selectedFile.exists())
            {
                System.out.println("File not found: " + args[0]);
                return;
            }
        }
        else
        {
            JFileChooser chooser = new JFileChooser();

            chooser.setCurrentDirectory(new File("src"));

            int result = chooser.showOpenDialog(null);

            if(result == JFileChooser.APPROVE_OPTION)
            {
                selectedFile = chooser.getSelectedFile();
            }
            else
            {
                System.out.println("No file selected.");
                return;
            }
        }

        try
        {
            List<String> lines =
                    Files.readAllLines(selectedFile.toPath());

            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            System.out.println("FILE CONTENTS:");
            System.out.println("---------------------");

            for(String line : lines)
            {
                System.out.println(line);

                lineCount++;

                if(!line.trim().isEmpty())
                {
                    wordCount += line.trim().split("\\s+").length;
                }

                charCount += line.length();
            }

            System.out.println("\nSUMMARY REPORT");
            System.out.println("---------------------");
            System.out.println("File Name: " + selectedFile.getName());
            System.out.println("Lines: " + lineCount);
            System.out.println("Words: " + wordCount);
            System.out.println("Characters: " + charCount);
        }
        catch(IOException e)
        {
            System.out.println("Error reading file.");
            e.printStackTrace();
        }
    }
}
