import java.io.*;

public class A1
{
    public static void main(String args[])
    {
        int chars = 0, words = 0, lines = 0;

        try
        {
            FileReader fr = new FileReader("input.txt");
            BufferedReader br = new BufferedReader(fr);

            String line;

            while((line = br.readLine()) != null)
            {
                lines++;

                chars += line.length();

                String str[] = line.split("\\s+");
                words += str.length;
            }

            br.close();

            System.out.println("Characters = " + chars);
            System.out.println("Words = " + words);
            System.out.println("Lines = " + lines);
        }
        catch(FileNotFoundException e)
        {
            System.out.println("File does not exist.");
        }
        catch(IOException e)
        {
            System.out.println(e);
        }
    }
}
