
import java.util.*; 
class Digts {
    // Write a Java program to count the number of digits in a given number.
    Digts() {
        int num = 345;
        int count = 0;
        while (num > 0) {
            num = num / 10;
            count++;
        }
        System.out.println(count);
    }
}

class Products_of_Digit {
    // Write a Java program to find the product of digits of a number
    Products_of_Digit() {
        int num = 345;
        int rem = 1;
        while (num > 0) {
            rem = rem * (num % 10);
            num = num / 10;
        }
        System.out.println(rem);
    }
}

class Largest1 {
    // Write a Java program to find the largest digit in a given number
    Largest1() {
        int num = 345;
        int max = 1;
        while (num > 0) {
            if (max < num % 10) {
                max = num % 10;
            }
            num = num / 10;
        }
        System.out.println(max);
    }
}

class Reverse_num {
    // Write a Java program to reverse a given number.
    Reverse_num() {
        int num = 345;
        int rem = 0;
        while (num > 0) {
            rem = rem * 10 + (num % 10);
            num = num / 10;
        }
        System.out.println(rem);
    }
}
class Solution {
    Solution(int[] x) {
      for(int i=x.length-1;i>=0;i--){
        if(x[i]+1==10){
            x[i]=0;
            x[i-1]=x[i-1]+1;
        }
      }
      x[x.length-1]= x[x.length-1]+1;
      System.out.println(Arrays.toString(x)); 
    }
}
public class W3D2T3 {
    public static void main(String[] args) {
        
        int[] arr={9,9,9,9};
        new Solution(arr);
    }
}