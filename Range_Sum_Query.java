public class Range_Sum_Query {
    //Given an array and multiple queries (L, R), calculate the sum of elements in each range
    public static void main(String[] args) {
        int[] arr={2,4,6,8,10};
        int[] sufix=new int[arr.length];
        int l=1;
        int r=3;
       
        for(int i=l;i<=r;i++){
            sufix[i]=sufix[i-1]+arr[i];
            if(i==r){
                System.out.println(sufix[r]);
            }
        } 
    }
}
