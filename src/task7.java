public class task7 {
     public static void main(String[] args){
         int[] arr = {12, 3, 44, 45, 76,4, 8, 56};
         int[] even = new int[8];
         int count = 0;
         for(int i = 0; i < arr.length; i++){
             if(arr[i] %2 == 0){
               even[count] = arr[i];
               count++;

             }
         }
         for(int i = 0; i < count; i++){
             System.out.print(even[i] + " ");
         }
     }
}
