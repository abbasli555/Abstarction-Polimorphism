package Task6;

public class PartTimeEmployee extends Employee{
    private int time;
    private double timeSalary;

    public PartTimeEmployee(String name, int time, double timeSalary){
        super(name);
        this.time = time;
        this.timeSalary = timeSalary;
    }

    @Override
    public double calculateSalary(){
        salary = time *  timeSalary;
        return salary;
    }
}
