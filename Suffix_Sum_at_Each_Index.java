public class Suffix_Sum_at_Each_Index {
      public static void main(String[] args) {
      int[] arr={2,4,6,8,10};
      int k=3;
        int[] sufix=new int[arr.length];
        sufix[k]=arr[k];
        for(int i=k;i>=0;i--){
            sufix[i]=arr[i]+sufix[i+1];
        }
         for(int i=0;i<=k;i++){
            System.out.println(sufix[i]);
         }  
    }
}
