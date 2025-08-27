import java.util.Scanner;

public class studentGrade {
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
        System.out.println("Enter total number of subject");
        int totalSubject=scan.nextInt();
        int totalMarks=0;

        for(int i=0;i<totalSubject;i++){
            System.out.println("Enters your marks"+i+"(out of 100");
            int marks = scan.nextInt();
            while(marks<0||marks>100){
                System.out.println("invalid marks entered marks should be 1-100 ");
                System.out.println("Enters your marks"+i+"(out of 100");
                marks=scan.nextInt();

            }
            totalMarks+=marks;

        }
        System.out.println("student result");
        System.out.println("Total marks obtain in all subject --> "+ totalMarks);
        int averagePercentage=totalMarks/totalSubject;
        System.out.println("Your average percentage is -->"+ averagePercentage);
        if (averagePercentage>=90){
            System.out.println("Your grade is 'A+'");
        }
        else if (averagePercentage>=80){
            System.out.println("Your grade is 'A'");
        }
        else if (averagePercentage>=70){
            System.out.println("Your grade is 'B+'");
        }
        else if (averagePercentage>=60){
            System.out.println("Your grade is 'B'");
        }
        else if (averagePercentage>=50){
            System.out.println("Your grade is 'C'");
        }
        else if (averagePercentage>=40){
            System.out.println("Your grade is 'D'");
        }
        else if (averagePercentage>=30){
            System.out.println("Your grade is 'E'");
        }
        else {
            System.out.println("Your grade is 'F'");
        }
    scan.close();
    }
}

