public class task8 {
     public static void main(String[] args){
         int[] temp = {18, 22, 32, 10, 15, 11, 42};
         int sum = 0;
         for(int i = 0 ; i < temp.length; i++){
             sum += temp[i];
         }
double average = (double) sum / temp.length;
         int count = 0;
         for (int i = 0; i < temp.length; i++){
             if (temp[i] > average){
                 count++;
             }
         }
         System.out.println("Average: " + average);
         System.out.println("Above: " + count);







     }
}
