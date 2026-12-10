public class Prefix_Sum_at_Each_Index {
    //Given an array and an index K, calculate the prefix sum up to index K.
    public static void main(String[] args) {
         int[] arr={2,4,6,8,10};
         int k=3;
        int[] sufix=new int[arr.length];
        sufix[0]=arr[0];
        System.out.println(sufix[0]);
        for(int i=1;i<=3;i++){
            sufix[i]=sufix[i-1]+arr[i];
            System.out.println(sufix[i]);
        }
        
    }
}
