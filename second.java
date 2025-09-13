// import java.util.Scanner;

// public class second {
//     public static void main(String[] args)
//     {
//         Scanner sc= new Scanner(System.in);

//         int age= sc.nextInt();    // take int as an input

//         if(age>18)
//         {
//             System.out.println("Adult");  // syso
//         }
//         else{
//             System.out.println("Not Adult");
//         }
//     }
// }

import java.util.Scanner;

public class second {

    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);

        int button= sc.nextInt();


        switch (button) {
            case 1:
            {
                System.out.println("Print 1");
                break;
            }

            case 2:{
                System.out.println("Print 2");
                break;
            }

            case 3:{
                System.out.println("Print 3");
                break;
            }
                
               
        
            default:
            {
                System.out.println("default 0");
                break;
            }
                
                
        }
    }
}