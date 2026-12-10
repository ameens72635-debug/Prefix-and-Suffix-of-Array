class Rotate_array{
    //Write a Java program to rotate all elements of an array one position to the left.
//Example:
//Input: {10, 20, 30, 40, 50}
//Output: {20, 30, 40, 50, 10}
    Rotate_array(){
     int[] arr={10, 20, 30, 40, 50};
      int sam=arr[0];
      int j=0;
      for(int i=1;i<arr.length;i++){
        arr[j]=arr[i];
        j++;
      }
      arr[arr.length-1]=sam;
      for(int i=0; i<arr.length;i++){
        System.out.println(arr[i]);
      }
    }
}
public class  W3D3T2C_A {
    public static void main(String[] args) {
        new Rotate_array();
    }
}
