import java.util.*;
public class Main{
    public static void main(String [] args)
    {
        int n,i,j,k,temp=0;
        Scanner sc= new Scanner(System.in);
        n=sc.nextInt();
        int arr[][]=new int[n][n];
        for(i=0;i<n;i++)
        for(j=0;j<n;j++)
        arr[i][j]=sc.nextInt();
        for(i=0;i<n;i++)
        {
        for(j=0;j<n;j++)
        {
        for(k=i+1;k<n;k++)
        {
            if(arr[i][j]<arr[k][j])
            {
                temp=arr[i][j];
                arr[i][j]=arr[k][j];
                arr[k][j]=temp;
            }
        }
        
    }
}
for (i=0;i<n;i++,System.out.println())
for(j=0;j<n;j++)
System.out.print(arr[i][j]+" ");
}
}