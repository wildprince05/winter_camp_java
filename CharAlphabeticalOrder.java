import java.util.*;

public class CharAlphabeticalOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first character: ");
        char ch1 = sc.next().charAt(0);

        System.out.print("Enter the second character: ");
        char ch2 = sc.next().charAt(0);

        System.out.println("Before sorting: " + ch1 + ", " + ch2);

        if(ch1 > ch2){
            char temp = ch1;
            ch1 = ch2;
            ch2 = temp;
        }

        System.out.println("After sorting: " + ch1 + ", " + ch2);

        sc.close();
    }
}
