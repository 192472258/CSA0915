import java.util.Scanner;

public class FOURTH {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int empNo;
        String empName;
        double salary, tax;

        empNo = sc.nextInt();
        sc.nextLine();
        empName = sc.nextLine();
        salary = sc.nextDouble();

        if (salary < 500000)
            tax = 0;
        else if (salary <= 750000)
            tax = salary * 0.05;
        else if (salary <= 1000000)
            tax = salary * 0.075;
        else if (salary <= 1500000)
            tax = salary * 0.10;
        else if (salary <= 2000000)
            tax = salary * 0.15;
        else
            tax = salary * 0.20;

        System.out.println(empNo);
        System.out.println(empName);
        System.out.println(salary);
        System.out.println(tax);

        sc.close();
    }
}