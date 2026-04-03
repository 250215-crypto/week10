import java.util.Scanner;
public class SafeCalculator {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        while(true){
            try{
                System.out.print("enter the first number (or 'exit': ");
                String input=scanner.nextLine();
                if (input.equalsIgnoreCase("exit")){
                    System.out.println("goodbye!");
                    break;
                }
                int num1=Integer.parseInt(input);
                System.out.print("enter second number");
                String input2=scanner.nextLine();
                int num2=Integer.parseInt(input2);
                int result=num1/num2;
                System.out.println("result: "+num1+"/"+num2+"="+result);
            }
            catch (ArithmeticException e){
                System.out.println("Error: cant divide by zero");
                System.out.println("try again");
            }
            catch (NumberFormatException e){
                System.out.println("Error: please enter valid integbers only");
            }
        }
    }
}
