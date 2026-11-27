public class task2 {
    public static void main(String[] args){
        int[] arr = {4, -6, 67, 9, -2, 33, -81, -2, 1, 21};
        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > 0  ){
                sum += arr[i];
            }
        }

        System.out.println("Sum: " + sum);


    }
}
