import java.util.*;
public class F2evenno {
    public static void main(String[]agrs){
        System.out.println("enter the number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i =1; i<=n; i++){
            if(i%2==0){
                System.out.println(i);
            }
        }

    }
}
