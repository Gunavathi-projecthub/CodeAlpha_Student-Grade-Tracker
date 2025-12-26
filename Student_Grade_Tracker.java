import java.util.Scanner;
public class Student_Grade_Tracker{
    public static void main(String[] args){
        //TO GET USER INPUT
        Scanner sc=new Scanner(System.in);
        System.out.println("----------STUDENT GRADE TRACKER----------");
        //TO GET THE TOTAL NUMBER OF STUDENTS AS n
        System.out.print("Enter Total Number of Students:");
        int n=sc.nextInt();
        //GET SUBJECT COUNT AS sc
        System.out.print("Enter number of papers to be appeared:");
        int sn=sc.nextInt();
        sc.nextLine();//TO REMOVE NEWLINE CHARECTER LEFT BY NEXTINT
        //ARRAYS TO STORE MARK DETAILS
        String sname[]=new String[sn];
        int marks[][]=new int[n][sn];
        int high=0;
        int low=0;
        String hname=null;
        String hsub=null;
        String lname=null;
        String lsub=null;
        int total[]=new int[n];
        double average[]=new double[n];
        System.out.println("---Getting Subject Details---");
        for(int i=0;i<sn;i++){
             System.out.print("Enter the name of the Paper "+(i+1)+":");
             sname[i]=sc.nextLine();
        }
        //ARRAY TO STORE REG NO AND NAME OF THE STUDENTS
        int regno[]=new int[n];
        String name[]=new String[n];
        //TO GET STUDENT DETAILS
        System.out.println("---Getting Student Details---");
        for(int i=0;i<n;i++){
            System.out.print("Enter register number for student "+(i+1)+":");
            regno[i]=sc.nextInt();
            sc.nextLine();
            System.out.print("Enter name for student "+(i+1)+":");
            name[i]=sc.nextLine();
            //TO GET EACH SUBJECT MARKS
            System.out.println("For Student "+regno[i]);
            for(int j=0;j<sn;j++){
                System.out.print("Marks obtained in "+sname[j]+":");
                marks[i][j]=sc.nextInt();
                total[i]+=marks[i][j]; 
                if(i==0 && j==0){
                   high=marks[i][j];
                   low=marks[i][j];
                   hname=name[i];
                   hsub=sname[j];
                   lname=name[i];
                   lsub=sname[j];
                }
                if(high<marks[i][j]){
                  high=marks[i][j];
                  hname=name[i];
                  hsub=sname[j];
                }
               if(low>marks[i][j]){
                  low=marks[i][j];
                  lname=name[i];
                  lsub=sname[j];
               }
            }    
            System.out.println("----------------");
        }
         System.out.println("Lowest marks :"+ low +" Obtained by Student "+ lname +" in the Paper "+ lsub);
         System.out.println("Highest Marks :"+ high +" Obtained by Student "+ hname +" in the paper "+ hsub);
        
        //TO DISPLAY 
        for(int i=0;i<n;i++){
            average[i]=(double) total[i]/sn;
            System.out.print(" | Reg No :"+ regno[i]+
                             " | Name :"+name[i]+
                             " | Total :"+total[i]+
                             " | Average :"+average[i] );
            if(average[i]>=90){
               System.out.println(" | Grade :O - Outstanding");
            }
            else if(average[i]>=80){
               System.out.println(" | Grade :A+ - Excellent |");
            }
            else if(average[i]>=70){
               System.out.println(" | Grade :A - Very Good |");
            }
            else if(average[i]>=60){
               System.out.println(" | Grade :B+ - Good |");
            }
            else if(average[i]>=50){
               System.out.println(" | Grade :B - Satisfactory |");
            }
            else if(average[i]>=40){
               System.out.println(" | Grade :C - Pass |");
            }
            else{
               System.out.println(" | Grade :U - Fail");
            }
        }
      sc.close();        
    }
}
