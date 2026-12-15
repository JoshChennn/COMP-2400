#include <iostream>
#include <string>
#include <memory>

class Employee
{
  int salary;
public:
  Employee(int salary) : salary(salary) { }
  int get_income() const {
    return salary;
  }
  int weekly_wage() const {
    return get_income() / 52;
  }
  std::string to_string() const {
    return "Employee $" + std::to_string(salary);
  }
};
class Salesperson : public Employee {
  int salary;
  int commission;
  // Salesperson(int salary, int commission) {
  //   this->salary = salary;
  //   this->commission = commission;
  // }
};

int main()
{
  std::unique_ptr<Employee> e1 = std::make_unique<Employee>(50000);
  // Salesperson has salary,commission
  std::unique_ptr<Salesperson> e2 = std::make_unique<Salesperson>(40000, 15000);
  std::unique_ptr<Employee> e3 = std::make_unique<Salesperson>(60000, 5000);
  
  std::cout << "e1 get_income(): " << e1->get_income() << "\n";
  std::cout << "e1 weekly_wage(): " << e1->weekly_wage() << "\n";
  std::cout << "e1 toString(): " << e1->to_string() << "\n";

  std::cout << "e2 get_income(): " << e2->get_income() << "\n";
  std::cout << "e2 weekly_wage(): " << e2->weekly_wage() << "\n";
  std::cout << "e2 toString(): " << e2->to_string() << "\n";

  std::cout << "e3 get_income(): " << e3->get_income() << "\n";
  std::cout << "e3 weekly_wage(): " << e3->weekly_wage() << "\n";
  std::cout << "e3 toString(): " << e3->to_string() << "\n";
}
