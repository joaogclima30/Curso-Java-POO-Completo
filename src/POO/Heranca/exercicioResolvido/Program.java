package POO.Heranca.exercicioResolvido;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of employees: ");
        int n = sc.nextInt();

        List<Employee> list = new ArrayList<>();


        for (int i = 0; i < n; i++) {
            System.out.printf("Employee #%d data:\n", (i + 1));

            System.out.println("Outsourced (y/n)?");
            char yesNo = sc.next().charAt(0);

            if (yesNo == 'y') {
                System.out.println("Name: ");
                String name = sc.next();
                System.out.println("Hours: ");
                Integer hours = sc.nextInt();
                System.out.println("Value per hour: ");
                Double valuePerHours = sc.nextDouble();
                System.out.println("Additional charge: ");
                Double additionalCharge = sc.nextDouble();

                list.add(new OutsourcedEmployee(name, hours, valuePerHours, additionalCharge));


            } else if (yesNo == 'n') {
                System.out.println("Name: ");
                String name = sc.next();
                System.out.println("Hours: ");
                Integer hours = sc.nextInt();
                System.out.println("Value per hour: ");
                Double valuePerHours = sc.nextDouble();

                list.add(new Employee(name, hours, valuePerHours));
            }
        }

        System.out.println("PAYMENTS");

        for (Employee emp : list) {
            System.out.println(emp.getName() + " - $ " + String.format("%.2f", emp.payment()));
        }


        sc.close();
    }
}
