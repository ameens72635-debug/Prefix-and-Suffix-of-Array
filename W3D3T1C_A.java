import java.util.Scanner;
class Second_Largest_Element{
    //Write a Java program to find the second-largest distinct element in an array without sorting.
    Second_Largest_Element(){
        int[] arr={10,20,30,49,51};
        int max=arr[0];
        int sec_max=arr[0];
       for(int i=0;i<arr.length;i++){ 
        if(max<arr[i]){
            sec_max=max;    
            max=arr[i];
        }
        else if(sec_max<arr[i] && sec_max!=max){sec_max=arr[i];}
        else{}
    }
        System.out.println("Second largest:"+sec_max);
    }
}
class Second_Smallest_Element{
    //Write a Java program to find the second-smallest distinct element in an array without sorting.


       Second_Smallest_Element(){
        int[] arr={10,20,30,49,51};
        int min=arr[0];
        int sec_min=arr[0];
       for(int i=0;i<arr.length;i++){ 
        if(min>arr[i]){
            sec_min=min; 
            min=arr[i];}
        else if (arr[i] < sec_min && arr[i] != min) {
                sec_min = arr[i];
        
        }
        
    }
    System.out.println("Second largest:"+sec_min);
}
}
class Count_Occurrences{
    //Write a Java program to count how many times a given number appears in an array.
    Count_Occurrences(){
        int[] arr={10,20,30,49,49}; 
        int torget=49;
        int count=0;
        for(int i=0;i<arr.length;i++){ 
            if(torget==arr[i]){
                count++;
            }
        }
        System.out.println(count);
    }
}
class Find_Duplicate_Elements{
     //Write a Java program to print all elements that appear more than once in an array.
     Find_Duplicate_Elements(){
        
     }
}
public class W3D3T1C_A {
    public static void main(String[] args){
      Scanner s=new Scanner(System.in);
      new Second_Smallest_Element();
    }
}
