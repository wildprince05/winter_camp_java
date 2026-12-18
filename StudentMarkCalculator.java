import java.util.*;

public class StudentMarkCalculator{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of subjects: ");
        int num = sc.nextInt();
        int total = 0;
        int[] marks = new int[num];
        for(int i=0; i<num; i++){
            System.out.print("Enter the marks of subject " + (i+1) + ": ");
            marks[i] = sc.nextInt();
            total = total + marks[i];
        }
        double average = total / num;
        System.out.println("Average of " + num + " subjects: " + average);
        sc.close();
    }
}