/**
 * Topic 5: Inheritance & Polymorphism (abstract classes, interfaces, overriding).
 */
class InheritancePolymorphism {
    interface Payable {
        double calculatePay();
    }

    static abstract class Employee implements Payable {
        protected final String name;

        protected Employee(String name) {
            this.name = name;
        }

        public String getRoleSummary() {
            return name + " -> Pay: " + String.format("%.2f", calculatePay());
        }
    }

    static class FullTimeEmployee extends Employee {
        private final double monthlySalary;

        public FullTimeEmployee(String name, double monthlySalary) {
            super(name);
            this.monthlySalary = monthlySalary;
        }

        @Override
        public double calculatePay() {
            return monthlySalary;
        }
    }

    static class ContractEmployee extends Employee {
        private final int hoursWorked;
        private final double hourlyRate;

        public ContractEmployee(String name, int hoursWorked, double hourlyRate) {
            super(name);
            this.hoursWorked = hoursWorked;
            this.hourlyRate = hourlyRate;
        }

        @Override
        public double calculatePay() {
            return hoursWorked * hourlyRate;
        }
    }

    public static void main(String[] args) {
        Employee[] team = {
            new FullTimeEmployee("Kiran", 75000),
            new ContractEmployee("Divya", 120, 650)
        };

        for (Employee emp : team) {
            System.out.println(emp.getRoleSummary());
        }
    }
}
