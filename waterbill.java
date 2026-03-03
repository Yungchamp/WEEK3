import java.util.Scanner;

public class waterbill {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Prompt user to enter water units consumed
        System.out.print("Enter water units consumed: ");
        double units = scanner.nextDouble();
        
        double totalBill = 0;
        
        // Calculate bill based on tiered pricing
        if (units >= 0 && units <= 30) {
            // 0-30 units at 20 KES per unit
            totalBill = units * 20;
        } else if (units > 30 && units <= 60) {
            // First 30 units at 20 KES, remaining at 25 KES
            totalBill = (30 * 20) + ((units - 30) * 25);
        } else if (units > 60) {
            // First 30 at 20 KES, next 30 at 25 KES, rest at 30 KES
            totalBill = (30 * 20) + (30 * 25) + ((units - 60) * 30);
        }
        
        // Display the total bill with 2 decimal places
        System.out.printf("Total water bill: %.2f KES%n", totalBill);
        
        scanner.close();
    }
}
