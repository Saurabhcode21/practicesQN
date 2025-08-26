import java.util.*;
public class leapyear {
    public static void main(String[]args){
    System.out.print("enter the year: ");
    Scanner sc = new Scanner(System.in);
    int year = sc.nextInt();
//  some error in this code
    if(year %4==0&& year%400==0 && year % 100 != 0){
        System.out.print(year+ " is a leap year.");
    }else{
        System.out.print(year +" is not a leap year,");
    }
    }
}
