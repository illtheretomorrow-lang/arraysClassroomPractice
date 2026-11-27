import java.util.Scanner;
public class task3 {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in) ;
       int[] arr = new int[8];
       int count = 0;
        System.out.print("Enter 8 numbers: ");
for (int i = 0; i < arr.length; i++){
   arr[i] = scanner.nextInt();
if (arr[i] >= 10 && arr[i] <= 20){
    count++;
}
}
        System.out.println("Count: " + count);

    }
}
