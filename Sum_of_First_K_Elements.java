public class Sum_of_First_K_Elements {
    //Find the sum of the first K elements using prefix sum.
    public static void main(String[] args) {
              int[] arr={2,4,6,8,10};
              int k=3;
        int[] sufix=new int[k+1];
        sufix[0]=arr[0];
        for(int i=1;i<=k;i++){
            sufix[i]=sufix[i-1]+arr[i];
            if(k==i){
                System.out.println(sufix[k]);
                break;
            }
        }
  
    }
}
