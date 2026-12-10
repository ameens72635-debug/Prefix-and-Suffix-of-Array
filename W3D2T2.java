class Pair{
    Pair(){
        int[] arr={10,20,30,40,50};
        for(int i=0;i<arr.length;i++){
           for(int j=1;j<arr.length;j++){
              System.out.println("Pair of given array:"+arr[i]+" "+arr[j]);
           }
        }
    }
}
class Combination{
    Combination(){
        int n=10;
        for(int i=1;i<=n;i++){
           for(int j=1;j<=n;j++){
              System.out.println("Pair of given array:"+i+" "+j);
           }
        }
    }
}
class Count{
    Count(){
        int count=0;
        int[] arr={10,20,30,40,50};
        for(int i=0;i<arr.length;i++){
           for(int j=0;j<arr.length;j++){
            if(arr[i]==arr[j]){count++;}
           }
        }
    System.out.println("Count of given array:"+count);
    }
}
class Duplicate{
    Duplicate(){
        int[] arr={10,20,10,20,50};
        for(int i=0;i<arr.length;i++){
           for(int j=i+1;j<arr.length;j++){
            if(arr[i]==arr[j]){
                System.out.println("array :"+arr[i]);
            }
           }
        }
    }
}
class Multi{
    Multi(){
        int n=10;
        for(int i=1;i<=n;i++){
            System.out.println("Mulitplication table for:"+i);
           for(int j=1;j<=n;j++){
            System.out.println(i+" * "+j+" = "+i*j);
           }
        }

    }
}
public class W3D2T2 {
    public static void main(String[] args) {
        new Multi();
    }
    
}
