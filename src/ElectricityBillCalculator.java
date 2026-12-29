import java.util.Scanner;
import java.io.*;

public class ElectricityBillCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Customer ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Units: ");
        int units = sc.nextInt();

        int bill;

        if (units < 0) {
            System.out.println("Invalid Units");
            sc.close();
            return;
        } else if (units <= 100)
            bill = units * 2;
        else if (units <= 200)
            bill = units * 3;
        else
            bill = units * 5;

        String details = "\nCustomer Name: " + name
                + "\nCustomer ID: " + id
                + "\nUnits: " + units
                + "\nTotal Bill: Rs. " + bill;

        System.out.println(details);

        try (FileWriter fw = new FileWriter("bill.txt", true)) {
            fw.write(details + "\n");
            System.out.println("Bill Saved Successfully!");
        } catch (IOException e) {
            System.out.println("File Error!");
        }

        sc.close();
    }
}