public class Intern extends Employee {
    private static final double MAX_SALARY = 20000.0;

    public Intern(String name, String email, int age, double salary) {
        super(name, email, age, 0);
        setSalary(salary);
    }

    @Override
    public void setSalary(double salary) {
        if (salary > MAX_SALARY) {
            throw new IllegalArgumentException("El salario del becario no puede exceder" + MAX_SALARY);
        }
        super.setSalary(salary);
    }
}