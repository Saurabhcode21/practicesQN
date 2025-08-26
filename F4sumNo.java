import java.util.*;
public class F4sumNo {
    public static void main(String[]agrs){
        System.out.println("enter the sum of number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for(int i=1;i<=n; i++){
            sum = sum+i;
            
        }
        System.out.println("Sum of number "+sum);

    }
}
