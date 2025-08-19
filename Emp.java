
package Empolyee;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Emp {
	public static void main(String[] args) {
		List<Map<String, String>> employees = new ArrayList<>();
		
		Map<String, String> emp1 = new HashMap<>();
		emp1.put("ID", "223311");
        emp1.put("Name", "Kumar");
        emp1.put("Department", "Java Developer");
        emp1.put("Location", "Hyderabad");
        emp1.put("Salary", "5LPA");
        employees.add(emp1);
        
        Map<String, String> emp2 = new HashMap<>();
        emp2.put("ID", "223344");
        emp2.put("Name", "Sneha");
        emp2.put("Department", "Pega Developer");
        emp2.put("Location", "Bangalore");
        emp2.put("Salary", "6LPA");
        employees.add(emp2);

        Map<String, String> emp3 = new HashMap<>();
        emp3.put("ID", "224455");
        emp3.put("Name", "Arjun");
        emp3.put("Department", "Python Developer");
        emp3.put("Location", "Mumbai");
        emp3.put("Salary", "7LPA");
        employees.add(emp3);

        System.out.println("Employee Details:");
        for (Map<String, String> emp : employees) {
            System.out.println("-------------------------");
            System.out.println("ID: " + emp.get("ID"));
            System.out.println("Name: " + emp.get("Name"));
            System.out.println("Department: " + emp.get("Department"));
            System.out.println("Location: " + emp.get("Location"));
            System.out.println("Salary: " + emp.get("Salary"));
        }
	}	
}
