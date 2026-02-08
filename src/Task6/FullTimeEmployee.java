package Task6;

public class FullTimeEmployee extends Employee{

    public FullTimeEmployee(String name, double salary){
        super(name);
        this.salary = salary;
    }

    @Override
    public double calculateSalary(){
        return salary;
    }
}
