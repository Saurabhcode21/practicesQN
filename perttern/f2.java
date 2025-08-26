import java.util.*;
public class f2 {
    public static void main(String [] args){

        // for(int i = 1; i<=4;i++){
        //     for(int j=1; j<=4; j++){
        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }

        // int num = 1;

        // for(int i=1; i<=4;i++){
        //     for(int j=1; j<=4; j++){
        //         System.out.print(num+" ");
        //         num = num+1;
                
        //     }
        //     System.out.println();
        // }
         
        int count = 1;
        for(int i=1; i<=4; i++){
            for(int j=1; j<=i; j++){
                System.out.print(j+" ");
                count ++;
            }
            System.out.println();
        }
    }
}
