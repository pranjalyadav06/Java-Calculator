import java.util.*;
public class calculator {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int n;
        do{
            System.out.print("Enter first number : ");
            int num1 = sc.nextInt();

            System.out.print("Enter an operator -> + , - , * , / , %  : ");
            char operator = sc.next().charAt(0);

            System.out.print("Enter second number : ");
            int num2 = sc.nextInt();

            switch (operator) {
                case '+':
                    System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
                    break;
                case '-' :
                    System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
                    break;
                case '*' :
                    System.out.println(num1 + " x " + num2 + " = " + (num1 * num2));
                    break;
                case '/' :
                    if(num2==0){
                        System.out.println("Can't divide by 0");
                    }
                    else{
                        System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
                    }
                    break;
                case '%' :
                    System.out.println(num1 + " % " + num2 + " = " + (num1 % num2));
                    break;
                default : System.out.println("Invalid operator");       
            }
            System.out.println("Enter 1 [YES] to do more calculation , else enter 0 [NO] to stop : ");
            n = sc.nextInt();

        }while(n==1);
        System.out.println("Thank you for using my calculator !");
        sc.close();   
    }
}