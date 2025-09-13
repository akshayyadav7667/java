// import java.util.Scanner;

// public class patter1 {
//     public static void main(String[] args)
//     {
//         System.out.println("Enter the side of the box");

//         Scanner sc= new Scanner(System.in);

//         int data= sc.nextInt();

//         for(int i=0;i<data;i++)
//         {
//             for(int j=0;j<data;j++)
//             {
//                 if(i==0 || i==data-1)
//                 {
//                     System.out.print("*");
//                 }
//                 else{
//                     if(j==0 || j==data-1)
//                     {
//                         System.out.print("*");
//                     }
//                     else{
//                         System.out.print(" ");
//                     }
//                 }
//             }
//             System.out.println();
//         }
//     }
// }





// import java.util.Scanner;

// public class patter1 {
//     public static void main(String[] args)
//     {
//         System.out.println("Enter the side of the box");

//         Scanner sc= new Scanner(System.in);

//         int data= sc.nextInt();

//         for(int i=0;i<data;i++)
//         {
//             for(int j=1;j<=data-i;j++)
//             {
//                 System.out.print(j);
//             }
//             System.out.println();
//         }

//     }
// }








import java.util.Scanner;

public class patter1 {
    public static void main(String[] args)
    {
        System.out.println("Enter the side of the box");

        Scanner sc= new Scanner(System.in);

        int data= sc.nextInt();
        int k=1;

        for(int i=1;i<=data;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print(k);
                k++;
            }
            System.out.println();
        }
    }
}
