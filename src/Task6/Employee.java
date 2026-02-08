package Task6;

public abstract class Employee {
    protected String name;
    public double salary;
    public Employee(String name){
        this.name = name;
    }

    public abstract double calculateSalary();

}
