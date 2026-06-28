import java.util.Scanner;

public class GroceryBillCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double couponAmount;
        double week1;
        double week2;
        double week3;
        double week4;
        double monthlyTotal;
        double weeklyAverage;
        double discountedMonthlyTotal;
        double discountedWeeklyAverage;

        System.out.print("Enter coupon amount as a decimal, such as .10 for 10%: ");
        couponAmount = input.nextDouble();

        if (couponAmount > 1.00 || couponAmount <= 0) {
            couponAmount = 0.10;
            System.out.println("Invalid coupon amount entered. Coupon amount has been set to 10%.");
        }

        System.out.print("Enter grocery bill for week 1: $");
        week1 = input.nextDouble();

        System.out.print("Enter grocery bill for week 2: $");
        week2 = input.nextDouble();

        System.out.print("Enter grocery bill for week 3: $");
        week3 = input.nextDouble();

        System.out.print("Enter grocery bill for week 4: $");
        week4 = input.nextDouble();

        monthlyTotal = week1 + week2 + week3 + week4;
        weeklyAverage = monthlyTotal / 4;

        discountedMonthlyTotal = monthlyTotal * (1 - couponAmount);
        discountedWeeklyAverage = discountedMonthlyTotal / 4;

        System.out.println();
        System.out.println("Grocery Bill Summary");
        System.out.println("--------------------");

        System.out.printf("Monthly total without coupon: $%.2f%n", monthlyTotal);
        System.out.printf("Weekly average without coupon: $%.2f%n", weeklyAverage);

        System.out.println();

        System.out.printf("Monthly total with coupon: $%.2f%n", discountedMonthlyTotal);
        System.out.printf("Weekly average with coupon: $%.2f%n", discountedWeeklyAverage);

        input.close();
    }
}
