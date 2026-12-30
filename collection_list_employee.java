import java.util.*;

class collection_list_employee{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> salary = new ArrayList<>();
        int n = 5;
        System.out.print("Enter 5 Employee Salaries: ");
        for(int i=0; i<n; i++){
            double s = sc.nextDouble();
            salary.add(s);
        }
        System.out.println("Emplyoee Salaries: " + salary);
        System.out.println("Emplyoee Salary count: " + salary.size());
        System.out.println("Does salary 25000 exist? " +  salary.contains(25000.0));
        salary.set(2,45000.0);
        System.out.println(salary);



    }
}