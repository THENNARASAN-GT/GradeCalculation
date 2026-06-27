import java.io.*;

public class GradeCalculation {
   public static void main(String[]args)throws IOException{
      BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
    System.out.println("Enter the no of subjects:");
    int numofsub=Integer.parseInt(br.readLine());
   double[] marks = new double[numofsub];
   double totalMarks = 0;
     
    for(int i=0;i<numofsub;i++){
        System.out.print("Enter marks obtained in subject " + (i + 1) + " (out of 100): ");
        marks[i]=Double.parseDouble(br.readLine());
        totalMarks=totalMarks+marks[i];

    
    
    if(marks[i]<0||marks[i]>100){
        System.out.println("Invalid marks! Please enter a value between 0 and 100: ");
        marks[i]=Double.parseDouble(br.readLine());
    }}

    
    double ap=totalMarks/numofsub;
    if(ap>=90){
        System.out.println("Grade:A");
    }else if(ap>=80){
        System.out.println("Grade:B");
    }else if(ap>=70){
        System.out.println("Grade:C");
    }else if(ap>=60){
        System.out.println("Grade:D");
    }
    else if(ap>=35){
        System.out.println("Grade:E");   
    }
    else{
        System.out.println(" Fail");
    }

}}

