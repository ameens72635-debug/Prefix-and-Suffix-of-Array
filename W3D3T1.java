import java.util.Scanner;
class  Print_Array_Elements{
    //Write a Java program to read N integers into an array and print all the elements.
    Print_Array_Elements(Scanner s){
        System.out.println("Enter a Array size:");
      int[] arr=new int[s.nextInt()];
      System.out.println("Enter a Array elements:");
      for(int i=0;i<arr.length;i++){
        arr[i]=s.nextInt();   // tc is O(n) and SC is O(1)
      }
      for(int i=0;i<arr.length;i++){
        System.out.println("Array Elements"+arr[i]);  // tc is O(n) and SC is O(1) and if we use Arrays.toString then SC is O(n)
      }
    }
} 
class Sum_of_Array_Elements{
    //Write a Java program to calculate the sum of all elements in an integer array.
    Sum_of_Array_Elements(){
      int[] arr={10,20,30,49,51};
      int add=0;
      for(int i=0;i<arr.length;i++){
        add=add+arr[i];
      }
      System.out.println("Sum of Array elements"+ add);
    }
}
class Average_of_Array_Elements{
    //Write a Java program to find the average of all elements in an array
    Average_of_Array_Elements(){
        int[] arr={10,20,30,49,51};
      int add=0;
      for(int i=0;i<arr.length;i++){
        add=add+arr[i];
      }
      System.out.println("AVG of Array elements"+ add/arr.length);
     }
}
class Count_Even_and_Odd_Numbers{
    //Write a Java program to count the number of even and odd elements in an array.
    Count_Even_and_Odd_Numbers(){
        int[] arr={10,20,30,49,51};
        int even=0;
        int odd=0;
       for(int i=0;i<arr.length;i++){ 
        if(arr[i]%2==0){even++;}
        else{odd++;}
    }
    System.out.println("Even number:"+even+"\nOdd numbers"+odd);
}
}
class Find_the_Largest_Element{
    //Write a Java program to find the largest element in an array
    Find_the_Largest_Element(){
     int[] arr={10,20,30,49,51};
        int max=arr[0];
       for(int i=0;i<arr.length;i++){ 
        if(max<arr[i]){max=arr[i];}
    }
    System.out.println("Max of Array "+max);
    }
}
class Find_the_Smallest_Element{
    Find_the_Smallest_Element(){
        int[] arr={10,20,30,49,51};
        int min=arr[0];
       for(int i=0;i<arr.length;i++){ 
        if(min>arr[i]){min=arr[i];}
    }
    System.out.println("Max of Array "+min);
    }
}
class Search_an_Element{
    //Write a Java program to search for a given element in an array using linear search.
    Search_an_Element(){
        int[] arr={10,20,30,49,51};
        int serch=49;
        for(int i=0;i<arr.length;i++){ 
        if(serch==arr[i]){
            System.out.println("Found at index "+i);
        break;}
    }
    }
}
class Count_Positive_Negative_and_Zero{
    //Write a Java program to count the positive numbers, negative numbers, and zeros in an array.
    Count_Positive_Negative_and_Zero(){
        int[] arr={10,20,30,49,51};
        int pos=0;
        int neg=0;
        int ze=0;
        for(int i=0;i<arr.length;i++){ 
        if(arr[i]>0){pos++;}
        else if(arr[i]<0){neg++;}
        else{ze++;}
        System.out.println("Positive count:"+pos+"\nNegative count:"+neg+"\nZero count:"+ze);
    }
}
}
class Print_Array_in_Reverse{
    //Write a Java program to print all array elements in reverse order.
    Print_Array_in_Reverse(){
        int[] arr={10,20,30,49,51};
      for(int i=arr.length;i>0;i--){
        System.out.println("Array Elements"+arr[i]);  // tc is O(n) and SC is O(1) and if we use Arrays.toString then SC is O(n)
      }  
    }
}
class Copy_an_Array{
    //Write a Java program to copy all elements from one array into another array.
    Copy_an_Array(){
       int[] arr={10,20,30,49,51};
       int[] copy=new int[arr.length];
        for(int i=0;i<arr.length;i++){
        copy[i]=arr[i];
        System.out.println("After copy array elements"+copy[i]);  
      }
    }
}
public class W3D3T1{
    public static void main(String[] args){
      Scanner s=new Scanner(System.in);
      new Print_Array_Elements(s);
      new Sum_of_Array_Elements();
      new Average_of_Array_Elements();
      new Count_Even_and_Odd_Numbers();
      new Find_the_Largest_Element();
      new Search_an_Element();
      new Copy_an_Array();
      new Find_the_Smallest_Element();
      new Print_Array_in_Reverse();
      new Count_Positive_Negative_and_Zero();
    }
}