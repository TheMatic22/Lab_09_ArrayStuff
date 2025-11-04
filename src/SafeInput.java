import java.util.Scanner;
public class SafeInput {
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high ) {
        Scanner input = new Scanner(System.in);
        int value = 0;
        boolean valid = false;

        do{
            System.out.println(prompt);
            if (input.hasNextInt()){
                value = input.nextInt();
                input.nextLine();
                if (value >= low && value <= high){
                    valid = true;
                }else{
                    System.out.println("Error: Input is not valid must be between " + low + "and" + high + ".");
                }
            }else{
                System.out.println("Please enter a valid integer.");
                input.nextLine();
            }
        }while(!valid);
        return value;
    }
}
