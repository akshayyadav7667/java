import java.util.Scanner;

public class pattern {
    public static void main(String[] args)
    {

        System.out.println("Enter the side");
        Scanner sc= new Scanner(System.in);

        
        int data= sc.nextInt();

        for(int i=0;i<data;i++)
        {
            for(int j=0;j<data;j++)
            {
                System.out.print('*');
            }
            System.out.println();
        }
    }
}
