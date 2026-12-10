import java.util.*;
 class Shopping_cart{
   Shopping_cart(Scanner s){
      double total=0;
     double cost=1;
    for(int i=0;i<5;i++){
            System.out.println("Enter aproduct price:");
            cost=cost*(s.nextDouble());
              System.out.println("Enter aproduct quntity:");
            cost=cost*(s.nextDouble());   
            total=total+cost;
            cost=1;
    }
    if(total>=3000){
       total=total-total*5/100;
       total=total+total*18/100;
       System.out.println("After 5% discount the total amount:"+total+" (with 18% GST)");
    }else{
        total=total+total*18/100;
       System.out.println(" The total amount:"+total+" (with 18% GST)");
    }
    }
}
class Employee_Attendance{
   Employee_Attendance(double monthly_salary,int days,Scanner s){
      System.out.println("Enter presented days:");
      double salary=s.nextDouble()* (monthly_salary/days);
      System.out.println("The salary is :"+salary);
   }
}
class ATMCash{
   ATMCash(Scanner s){
       System.out.println("Enter the balance amount:");
       double balance=s.nextDouble();
        System.out.println("Enter withdraw amount:");
        double withdraw=s.nextDouble();
         if(withdraw<balance-1000){
            double amount=balance-withdraw;
            System.out.println("The withdram amount :"+amount);
        }else{
         System.out.println("Invalid account balance:");
        }
   }
}
class TrainTicket{
   TrainTicket(Scanner s){
         double min;
          double price;
          int age;
          int dis;
   System.out.println("1 Sleper class \n 2 AC calss \n 3 General \n Select optuon");
    switch (s.nextInt()) {
      case 1:
         min=500;
         System.out.println("Enter age:");
         age=s.nextInt();
         System.out.println("Enter distance:");
          dis=s.nextInt();
         if(age>=15){
             price=50*dis;
         }else{
           price=25*dis;
         }
         System.out.println("the ticket price is :"+(min+price));
         break;
      case 2:
         min=300;
         System.out.println("Enter age:");
         age=s.nextInt();
         System.out.println("Enter distance:");
         dis=s.nextInt();
         if(age>=15){
             price=30*dis;
         }else{
           price=15*dis;
         }
         System.out.println("the ticket price is :"+(min+price));
         break;
      case 3:
         System.out.println("Enter age:");
         age=s.nextInt();
         System.out.println("Enter distance:");
         dis=s.nextInt();
         if(age>=15){
             price=10*dis;
         }else{
           price=5*dis;
         }
         System.out.println("the ticket price is :"+price);
         break;
      default:System.out.println("Enter valid option");
         break;
    }
} 
}
class ElectricityConsumption{
   ElectricityConsumption(Scanner s){
     double units=0;
     double max=0;
     double con;
     System.out.println("Enter 6 Months Consumsion units:");
     for(int i=0;i<6;i++){
      con=s.nextInt();
      units=units+con;
      if(max<con){
         max=con;
      }
     }
     System.out.println("The total consumsion :"+units);
     System.out.println("The Average consumsion :"+units/6);
     System.out.println("The Highest consumsion :"+max);
   }
}
public class Main{
   public static void main(String[] args) {
      Scanner s =new Scanner(System.in);
      new ElectricityConsumption(s);
   }
}