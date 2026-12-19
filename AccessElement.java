import java.util.*;

public class AccessElement{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.print("Enter the elements of the array: ");
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }

        try{
            System.out.print("Enter the index to be accessed: ");
            int index = sc.nextInt();

            System.out.print("The element at the index is: " + arr[index]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array out of bound index value");
        }
        sc.close();
    }
}
