import java.io.*;

public class A2
{
    public static void main(String args[])
    {
        int count = 0;

        try
        {
            BufferedReader br = new BufferedReader(new FileReader("file1.txt"));
            PrintWriter pw = new PrintWriter(new FileWriter("file2.txt"));

            String line;

            while((line = br.readLine()) != null)
            {
                while(line.contains("word1"))
                {
                    line = line.replaceFirst("word1","word2");
                    count++;
                }

                pw.println(line);
            }

            br.close();
            pw.close();

            System.out.println("Number of Replacements = " + count);
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
