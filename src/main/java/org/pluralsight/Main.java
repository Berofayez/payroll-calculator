package org.pluralsight;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter employee name");
        String employeeName = scanner.nextLine();

        System.out.println("How many hours you work?");
        float workHours = scanner.nextFloat();

        System.out.println("what is your pay rate");
        float payRate = scanner.nextFloat();

        displayPayrollCalculation(employeeName, workHours, payRate);

    }


    static void displayPayrollCalculation(String name, float workHours, float payRate){
        float grossPay = workHours * payRate;
        System.out.println(name + " gross pay is " + grossPay);
    }
}
