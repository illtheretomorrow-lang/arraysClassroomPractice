public class task4 {
    public static void main(String[] args){
        int[] arr = {67, -81, 4, 33, 63, 16, -44};
int min = arr[0] ;
int index = 0;
for(int i = 0; i < arr.length; i++){
    if(arr[i] < min){
        min = arr[i];
        index = i;
    }
}
        System.out.println("Min: " + min);
        System.out.println("Index: " + index);





    }
}
