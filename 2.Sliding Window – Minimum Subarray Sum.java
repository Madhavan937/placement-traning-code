import java.util.*;
      public class Main{
          public static void main (String[] args) {
       Scanner sc = new Scanner(System.in);
        int []arr = {3,4,0,6,7,8,9,5};
        int k = sc.nextInt();
        int i,j;
        int sum = 0;
        for(i = 0; i <k ; i++)
            sum+=arr[i];
            int min_sum = sum;
            for(j = k; j < arr.length; j++){
                sum=sum-arr[j-k]+arr[j];
                min_sum = Math.min(min_sum,sum);
            }
        System.out.println(min_sum);
          }
      }