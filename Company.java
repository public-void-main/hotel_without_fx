import java.util.ArrayList;

public class Company {
    int discount;
    int e_id[];
    String e_name[];
    String Name;
    int e_count;
    int c_id;
    class Employee{
    int id;
    String name;
        Employee(int id, String name){
            this.id = id;
            this.name = name;
        }

    }
    ArrayList<Employee> employees = new ArrayList<>();

    Company(String Name,int c_id,int discount){
        this.Name=Name;
        this.c_id=c_id;
        this.discount=discount;
    }
    public int getDiscount() {
        return discount;
    }
    public void addEmployees(int e_id, String e_name){
    Employee e = new Employee(e_id, e_name);
    employees.add(e);

    TextToCsv.appendToTextFile(
        "Company_Employee_Details.csv",
        "Company_Name,Company_ID,Employee_ID,Employee_Name,Discount",
        Name,
        String.valueOf(c_id),
        String.valueOf(e.id),
        e.name,
        String.valueOf(discount)
    );
}
}
