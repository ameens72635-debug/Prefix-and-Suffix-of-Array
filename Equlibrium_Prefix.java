public class Equlibrium_Prefix {
    public static void main(String[] args) {
        int[] arr={1,1,1,1,5,2,2};
        int n=arr.length;
       
        for(int  pviot=1; pviot<=n-2; pviot++){
              int lef_sum=0;
              int rig_sum=0;
             for(int j=0;j<n;j++){
                if(j<pviot){
                lef_sum+=arr[j];
             }
             else if(j>pviot){
                rig_sum+=arr[j];
             }
             }
            if(lef_sum==rig_sum){
                System.out.println(pviot);
            }
        
        }
    }
}
