package Task6;

public class Freelancer extends Employee{

    private int project;
    private double projectPayment;

    public Freelancer(String name, int project, double projectPayment){
        super(name);
        this.project = project;
        this.projectPayment = projectPayment;
    }

    @Override
    public double calculateSalary(){
        salary = project * projectPayment;
        return salary;
    }
}
