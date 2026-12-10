public class Sum_of_Last_K_Elements {
    //Find the sum of the last K elements using suffix sum.
    public static void main(String[] args) {
        int[] arr={2,4,6,8,10};
      int k=2;
        int[] sufix=new int[arr.length];
        sufix[arr.length-1]=arr[arr.length-1];
        for(int i=arr.length-2;i>=k;i--){
            sufix[i]=arr[i]+sufix[i+1];
            if(i==k){
                System.out.println(sufix[k]);
        }
        }
    }

}
