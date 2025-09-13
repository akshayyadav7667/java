import java.util.Scanner;

public class four {

    public static void printName(String name)
    {
        System.out.println(name);
        return ;
    }
    public static void main(String[] args)
    {
        System.out.println("Enter the name : -");

        Scanner sc= new Scanner(System.in);

        String  name=sc.nextLine();

        printName(name);
    }
}
