public class Sufix_sum{
    public static void main(String[] args) {
      int[] arr={2,4,6,8,10};
        int[] sufix=new int[arr.length];
        sufix[arr.length-1]=arr[arr.length-1];
        for(int i=arr.length-2;i>=0;i--){
            sufix[i]=arr[i]+sufix[i+1];
        }
         for(int i=0;i<arr.length;i++){
            System.out.println(sufix[i]);
         }  
    }
}