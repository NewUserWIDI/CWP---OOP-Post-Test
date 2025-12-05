package posttest2;

/**
 * Interface defining salary calculation behavior.
 */
public interface Payable {
    double calculateSalary(Employee emp);
    double calculateSalary(Employee emp, double bonus);
}
