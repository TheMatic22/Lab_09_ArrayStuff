import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int[] dataPoints = new int[100];
        Random rand = new Random();
        Scanner in = new Scanner(System.in);

        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;
        }

        System.out.printf("Average of dataPoints is: %.2f\n", getAverage(dataPoints));

        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i]);
            if (i < dataPoints.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();

        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
        }
        double average = (double) sum / dataPoints.length;

        System.out.println("The sum of all values in the dataPoints array is: " + sum);
        System.out.printf("The average of the values in the dataPoints array is: %.2f\n", average);

        // Task 5: Prompt user for a number between 1 and 100 using SafeInput
        int userValue = SafeInput.getRangedInt(in, "Enter a number between 1 and 100: ", 1, 100);
        int matchCount = 0;
        System.out.println("You entered: " + userValue);

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == userValue) {
                matchCount++;
            }
        }
        System.out.println("The value " + userValue + " was found " + matchCount + " time(s) in the dataPoints array.");

        int searchValue = SafeInput.getRangedInt(in, "Enter another number to search for (1-100): ", 1, 100);
        boolean found = false;
        int foundIndex = -1;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchValue) {
                found = true;
                foundIndex = i;
                break;
            }
        }
        if (found) {
            System.out.println("The value " + searchValue + " was found in the array index " + foundIndex);
        }else{
            System.out.println("The value " + searchValue + " was not found in the dataPoints array.");
        }
        int min = dataPoints[0];
        int max = dataPoints[0];

        for (int i = 1; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
        }
        System.out.println("The minimum value is " + min);
        System.out.println("The maximum value is " + max);
    }
    public static double getAverage(int values[]){
        int sum = 0;

        for (int i = 0; i < values.length; i++) {
            sum += values[i];
        }
        return (double) sum / values.length;
    }
}
