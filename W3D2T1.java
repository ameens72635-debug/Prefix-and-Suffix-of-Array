

class Elements{
    Elements(){
      int[] arr={10,20,30,40,50};
      int first=arr[0];
      int midle=arr[arr.length/2];
      int last=arr[arr.length-1];
      System.out.println(first+"first");
       System.out.println(midle+"midel");
        System.out.println(last+"last");
    }
}
class Sum{
    Sum(){
        int sum=0;
        int[] arr={10,20,30,40,50};
        for(int i=0;i<arr.length;i++){
           sum+=arr[i];
        }
        System.out.println("sum"+sum);
    }
}
class Largest{
    Largest(){
        int max=0;
        int[] arr={10,20,30,40,50};
        for(int i=0;i<arr.length;i++){
            if(max<arr[i])
           max=arr[i];
        }
        System.out.println(max+"max");
    }
}
class Count{
    Count(){
        int even=0;
        int odd=0;
        int[] arr={10,20,30,40,50};
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){ even++;}
             else{odd++;}  
        }
        System.out.println("Even"+even);
        System.out.println("ODD"+odd);
    }
}
class LinerSearch{
    LinerSearch(){
        int torget=30;
        int[] arr={10,20,30,40,50};
        for(int i=0;i<arr.length;i++){
            if(arr[i]==30){System.out.println("Found at index of:"+i); } 
        }
    }
}
public class W3D2T1{
    public static void main(String[] args) {
        new Elements();
        new Count();
        new Largest();
        new Sum();
        new LinerSearch();
    }
}