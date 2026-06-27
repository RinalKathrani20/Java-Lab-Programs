import java.util.Scanner;

class book{
    private String author_name;

    book(String author_name)
    {
        this.author_name=author_name;
    }

    String get_author_name()
    {
        return this.author_name;
    }

    void display()
    {
        System.out.println("Author name="+author_name);
    }
}

class book_publication extends book
{
    private String title;

    book_publication(String author_name,String title)
    {
        super(author_name);
        this.title=title;
    }

    void display()
    {
        System.out.println("Title of book publication:"+this.title);
        
        System.out.println("Author of book publication:"+get_author_name());
    }

}

class paper_publication extends book{
    private String title;

    paper_publication(String author_name,String title)
    {
        super(author_name);
        this.title=title;
    }

    void display()
    {
        System.out.println("Title of paper publication:"+this.title);
        
        System.out.println("Author of paper publication:"+get_author_name());
    }

}

public class A4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Author name:");
        String author_name=sc.nextLine();

        System.out.println("Enter title:");
        String title=sc.nextLine();

        System.out.println("which publication?");
        String type=sc.nextLine();

        book b;

        if(type.equalsIgnoreCase("Book publication"))
        {
            b=new book_publication(author_name, title);
        }
        else{
            b=new paper_publication(author_name, title);
        }

        b.display();

        

    }
}
    