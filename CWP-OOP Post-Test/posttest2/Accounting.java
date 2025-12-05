package posttest2;

/**
 * Accounting department employee that can calculate salaries
 * if the ID is special (A001).
 */
public class Accounting extends Employee implements Payable {

    public Accounting(String id, String name, String gender, int age) {
        super(id, name, gender, age, "Accounting");
    }

    private boolean isSpecial() {
        return getId().equals("A001");
    }

    private double getBaseSalary(Employee emp) {
        switch (emp.getRole()) {
            case "Staff": return 5000.0;
            case "Manager": return 7000.0;
            default: return 0.0;
        }
    }

    @Override
    public double calculateSalary(Employee emp) {
        if (!isSpecial()) {
            System.out.println("You do not have access to calculate salary!");
            return 0.0;
        }
        return getBaseSalary(emp);
    }

    @Override
    public double calculateSalary(Employee emp, double bonus) {
        if (!isSpecial()) {
            System.out.println("You do not have access to calculate salary!");
            return 0.0;
        }

        double base = getBaseSalary(emp);
        return base + (base * bonus);
    }

    @Override
    public String getEmployeeInfo() {
        String baseInfo = super.getEmployeeInfo()
                + " | Only special Accounting can calculate salaries for Staff & Manager";

        return isSpecial() ? baseInfo + " | Special Accounting" : baseInfo;
    }
}
