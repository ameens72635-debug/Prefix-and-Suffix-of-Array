public class Update_Prefix_Sum {
    //Given an array, update one element and rebuild the prefix sum array to answer range-sum queries correctly.
    public static void main(String[] args) {
        int[] arr={2,4,6,7,10};
        int[] sufix=new int[arr.length];
        sufix[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            sufix[i]=sufix[i-1]+arr[i];
        }
         for(int i=0;i<arr.length;i++){
            System.out.println(sufix[i]);
         }
    }

}
