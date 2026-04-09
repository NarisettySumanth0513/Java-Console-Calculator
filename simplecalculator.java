import java.util.Scanner;
public class simplecalculator {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 1st Number:");
        int a=sc.nextInt();
        System.out.println("Enter 2nd Number:");
        int b=sc.nextInt();
        System.out.println("Choose a Operation.");
        System.out.println(" 1.Addition\n 2.Subtracation \n 3.Multiplication\n 4.Division\n");
        int choice=sc.nextInt();
        switch(choice){
            case 1: System.out.println("Addition\n");
                    System.out.println(a+b);
                    break;

            case 2: System.out.println("Subtraction\n");
                    System.out.println(a-b);
                    break;
                    
            case 3: System.out.println("Multiplication\n");
                    if(a==0||b==0){
                        break;
                    }else{
                        System.out.println(a*b);
                    }
                    break;

            case 4: System.out.println("Division\n");
                    if(b==0){
                        break;
                    }else{
                        System.out.println(a/b);
                    }
                    break;

            default: System.out.println("Please enter another number\n");
        }
    }
}
