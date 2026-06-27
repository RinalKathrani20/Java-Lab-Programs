import java.io.*;

public class A2
{
    public static void main(String args[])
    {
        File f=new File(args[0]);

        if(f.isFile())
        {
            System.out.println("It is a File.");
            System.out.println("File Size = "+f.length()+" bytes");
        }
        else if(f.isDirectory())
        {
            System.out.println("It is a Directory.");

            String files[]=f.list();

            for(String file:files)
            {
                System.out.println(file);
            }
        }
        else
        {
            System.out.println("File or Directory does not exist.");
        }
    }
}
