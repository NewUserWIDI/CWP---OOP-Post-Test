package posttest2;

public class Main {
    public static void main(String[] args) {

        Employee budi = new Employee("E001", "Budi", "Male", 25, "Staff");
        Employee dewi = new Employee("E002", "Dewi", "Female", 35, "Manager");

        System.out.println(budi.getEmployeeInfo());
        System.out.println(dewi.getEmployeeInfo());
        System.out.println("---------------------------------------------");

        Accounting armi = new Accounting("A001", "Armi", "Female", 30);
        System.out.println(armi.getEmployeeInfo());
        System.out.println("Salary for Budi: " + armi.calculateSalary(budi));
        System.out.println("Salary for Dewi with bonus 10%: " + armi.calculateSalary(dewi, 0.1));

        System.out.println("---------------------------------------------");

        Accounting novan = new Accounting("A002", "Novan", "Male", 28);
        System.out.println(novan.getEmployeeInfo());
        System.out.println("Salary for Budi: " + novan.calculateSalary(budi));
        System.out.println("Salary for Dewi with bonus 10%: " + novan.calculateSalary(dewi, 0.1));
    }
}


