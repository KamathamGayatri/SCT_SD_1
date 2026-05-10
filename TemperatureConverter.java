import java.util.Scanner;
public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        double temperature, result;
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.println("3. Celsius to Kelvin");
        System.out.println("4. Kelvin to Celsius");
        System.out.print("\nEnter your choice:");
        choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.print("Enter temperature in Celsius: ");
                temperature = sc.nextDouble();
                result = (temperature * 9/5) + 32;
                System.out.println("Temperature in Fahrenheit: " + result);
                break;
            case 2:
                System.out.print("Enter temperature in Fahrenheit: ");
                temperature = sc.nextDouble();
                result = (temperature - 32) * 5/9;
                System.out.println("Temperature in Celsius: " + result);
                break;
            case 3:
                System.out.print("Enter temperature in Celsius: ");
                temperature = sc.nextDouble();
                result = temperature + 273.15;
                System.out.println("Temperature in Kelvin: " + result);
                break;
            case 4:
                System.out.print("Enter temperature in Kelvin: ");
                temperature = sc.nextDouble();
                result = temperature - 273.15;
                System.out.println("Temperature in Celsius: " + result);
                break;
            default:
                System.out.println("Invalid choice!");
        }
        sc.close();
    }
}
