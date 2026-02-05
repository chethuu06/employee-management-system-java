
import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<Employee> list = new ArrayList<>();

        list.add(new Employee(1,"Rahul",25000));
        list.add(new Employee(2,"Anil",30000));

        for(Employee e:list){
            e.display();
        }
    }
}
