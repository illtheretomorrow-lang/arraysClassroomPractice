public class task6 {
    public static void main (String[] args){
int[] arr = {21, 7, 81, 12, 63, 78, -99, 66};
int count = 0;
for (int i = 0; i < arr.length; i++) {
    if (arr[i] > arr[0]){
        count++;
    }
}
        System.out.println("Count: " + count);






    }
}
