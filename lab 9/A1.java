import java.util.Scanner;

class Student
{
    int id_no;
    int no_of_subjects_registered;
    int subject_code[];
    int subject_credits[];
    char grade_obtained[];
    double spi;

    Student(int id_no,int no_of_subjects_registered)
    {
        this.id_no=id_no;
        this.no_of_subjects_registered=no_of_subjects _registered;

        System.out.println("id_no:"+id_no);
        System.out.println("no_of_subjects_resgistered:"+no_of_subjects_registered);
    }
    
    void calculate_spi()
    {
        int Grademarks;
        int tot_credits=0;
        int tot_marks=0;

        for(int i=0;i<no_of_subjects_registered;i++)
        {
        if(grade_obtained[i]=='A')
        {
            Grademarks=10;
        }
        else if(grade_obtained[i]=='B')
        {
            Grademarks=8;
        }
        else if(grade_obtained[i]=='C')
        {
            Grademarks=6;
        }
        else if(grade_obtained[i]=='D')
        {
            Grademarks=4;
        }
        else{
            Grademarks=0;
        }
        
        tot_marks=tot_marks+subject_credits[i]*Grademarks;
        tot_credits=tot_credits+subject_credits[i];
        
    }
    System.out.println("SPI="+(tot_marks/tot_credits));

}
 void display() {
        System.out.println("ID: " + id_no);
        System.out.println("SPI: " + spi);
    }
}



public class A1{
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Number of students:");
        int tot_stud=sc.nextInt();

        Student s[]=new Student[tot_stud];
        
        for(int i=0;i<tot_stud;i++)
        {
            System.out.println("For student "+(i+1));

            System.out.println("Enter Stud_ID:");
            int id=sc.nextInt();

            System.out.println("Enter number of subjects:");
            int tot_sub=sc.nextInt();


            s[i]=new Student(id, tot_sub);

            for(int j=0;j<tot_sub;j++)
            {
                System.out.println("Enter sub_code:");
                s[i].subject_code[j]=sc.nextInt();

                System.out.print("Enter subject credit: ");
                s[i].subject_credits[j] = sc.nextInt();

                System.out.print("Enter grade (A/B/C/D): ");
                s[i].grade_obtained[j] = sc.next().charAt(0);


            }


            s[i].calculate_spi();

        }
        System.out.println("\n--- Student Details ---");
        for(int i = 0; i < tot_stud; i++) {
            s[i].display();
        }
    }
}