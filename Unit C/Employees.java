public class Employees {
  public static void main(String[] args) {
    Employee e1 = new Employee(50000);
    // Salesperson has salary,commission
    Salesperson e2 = new Salesperson(40000, 15000);
    Employee e3 = new Salesperson(60000, 5000);
  
    System.out.println("e1 getIncome(): " + e1.getIncome());
    System.out.println("e1 weeklyWage(): " + e1.weeklyWage());
    System.out.println("e1 toString(): " + e1);
  
    System.out.println("e2 getIncome(): " + e2.getIncome());
    System.out.println("e2 weeklyWage(): " + e2.weeklyWage());
    System.out.println("e2 toString(): " + e2);
  
    System.out.println("e3 getIncome(): " + e3.getIncome());
    System.out.println("e3 weeklyWage(): " + e3.weeklyWage());
    System.out.println("e3 toString(): " + e3);
  }
}

class Employee {
  private int salary;
  public Employee(int salary) {
    this.salary = salary;
  }
  public int getIncome() {
    return salary;
  }
  public int weeklyWage() {
    return getIncome() / 52;
  }
  public String toString() {
    return "Employee $" + salary;
  }
}

class Salesperson extends Employee {
    int salary;
    int commission;
    public Salesperson(int salary, int commission) {
        super(salary + commission);
        this.salary = salary;
        this.commission = commission;
    }
    public String toString() {
        return "Salesperson base salary $" + salary + " commission $" + commission;
    }
}