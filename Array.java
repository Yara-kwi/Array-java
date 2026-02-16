package Array_ADT;
import java.util.Random; 

public class Array_Exercises {
    
    public static int[] generate(int start, int end, int sz) {
        Random rand = new Random();
        int[] numbers = new int[sz];
        
        for (int i = 0; i < sz; i++) {
            numbers[i] = rand.nextInt(end - start) + start;
        }
        return numbers;
    }

    public static double calculate_mean(int[] numbers) {
        double sum = 0;
        
        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
        }
        
        return sum / numbers.length;
    }

    public static double calculate_std(int[] numbers) {
        double mean = calculate_mean(numbers);
        double sumOfSquares = 0;

        for (int i = 0; i < numbers.length; i++) {
            
            double diff = numbers[i] - mean;
            
            sumOfSquares = sumOfSquares + (diff * diff);
        }

        double variance = sumOfSquares / numbers.length;


        return Math.sqrt(variance);
    }

    public static void main(String[] args) {
        
        int[] numbers = generate(1, 20, 100);
        
        double mean = calculate_mean(numbers);
        double std = calculate_std(numbers);
        
        System.out.println("The Mean is: " + mean);
        System.out.println("The Standard Deviation is: " + std);
    }
}
