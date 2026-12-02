package heranca.polimorfismo.abstracts.fixation.exercise;

import heranca.polimorfismo.abstracts.fixation.exercise.entities.CompanyPerson;
import heranca.polimorfismo.abstracts.fixation.exercise.entities.IndividualPerson;
import heranca.polimorfismo.abstracts.fixation.exercise.entities.Person;
import heranca.polimorfismo.abstracts.fixation.exercise.entities.PersonType;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        List<Person> list = new ArrayList<>();
        double total = 0;

        System.out.print("Enter the number of tax payers: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {
            System.out.println("Tax payer #" +i+ " data:");
            System.out.print("Individual or company (i/c): ");
            char p = sc.next().charAt(0);
            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Annual income: ");
            double income = sc.nextDouble();

            if(p == 'i') {
                System.out.print("Health expenditures: ");
                double healthSpent = sc.nextDouble();
                list.add(new IndividualPerson(name, income, healthSpent));
            } else if (p == 'c') {
                System.out.print("Number of employees: ");
                int empNum = sc.nextInt();
                list.add(new CompanyPerson(name, income, empNum));
            }
        }
        System.out.println("");
        System.out.println("TAXES PAID:");
        for(Person p : list) {
            System.out.println(p);
            total += p.calculateTax();
        }

        System.out.println("");
        System.out.printf("TOTAL TAXES: %.2f", total);

    }
}
