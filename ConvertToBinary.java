import java.util.Scanner;
/**
 * Write a description of class ConvertToBinary here.
 *
 * @author Nathan Taylor
 * @version 12/6/2026
 */
public class ConvertToBinary
{
    public static void main(String[] args){
        Scanner scnr = new Scanner(System.in);
        String input = "";
        
        while(!input.equalsIgnoreCase("done")){
            System.out.print("Enter an integer in [0, 2147483647] or done to end:  ");
            input = scnr.nextLine();
            if(!input.equalsIgnoreCase("done")){
                int number = Integer.parseInt(input);
                Stack<Integer> stack = new Stack<Integer>();
                
                if(number == 0){
                    stack.push(0);
                }else{
                    while(number>0){
                        stack.push(number % 2);
                        number = number /2;
                    }
                }
                System.out.print("The equivalent binary number is: ");
                
                while(!stack.isEmpty()){
                    System.out.print(stack.pop());
                }
                System.out.println();
                System.out.print("Press Enter to continue");
                scnr.nextLine();
            }
        }
    }
}