package Task6;

import java.util.ArrayList;

public class Main {
    static void main(String[] args) {
        ArrayList<Employee> list = new ArrayList<>();
        FullTimeEmployee timeEmployee = new FullTimeEmployee("ALI", 200);
        PartTimeEmployee timeEmployee1 = new PartTimeEmployee("AKBAR",8,15);
        Freelancer freelancer = new Freelancer("DADASH", 5,20);

        list.add(timeEmployee);
        list.add(timeEmployee1);
        list.add(freelancer);

        for (Employee n : list){
            System.out.println(n.name + " Maas " + n.calculateSalary());
        }
    }
}
