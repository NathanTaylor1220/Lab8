import java.util.Scanner;
/**
 * Write a description of class PostFixCalculator here.
 *
 * @author Nathan Taylor
 * @version 12/5/2026
 */
public class PostFixCalculator
{
    public static void main(String[] args){
        Scanner scnr = new Scanner(System.in);
        String input = "";
        
        while(!input.equalsIgnoreCase("done")){
            System.out.print("Enter a postfix expression or DONE to end: ");
            input = scnr.nextLine();
            
            if(!input.equalsIgnoreCase("done")){
                Stack<Double> stack = new Stack<Double>();
                String[] parts = input.split(" ");
                
                for(String part : parts){
                    if(part.equals("+") || part.equals("-") || part.equals("*") || part.equals("/")){
                        double right = stack.pop();
                        double left = stack.pop();
                        double result = 0;
                        if (part.equals("+")){
                            result = left + right;
                        }else if (part.equals("-")){
                            result = left - right;
                        }else if (part.equals("*")){
                            result = left * right;
                        }else{
                            result = left / right;
                        }
                        stack.push(result);
                    }else{
                        stack.push(Double.parseDouble(part));
                    }
                }
                System.out.println();
                System.out.println("The expression " + input + " evaluates to " + stack.pop() + ".");
                System.out.println();
                System.out.println("Press Enter to continue");
                scnr.nextLine();
            }
        }
    }
}