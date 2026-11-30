public class Department implements OrganizationElement {
    private Employee[] employees;

    public Department(Employee[] employees) {
        this.employees = employees;
    }

    public Employee[] getEmployees() {
        return employees;
    }

    @Override
    public String accept(ReportVisitor visitor) {
        return visitor.visitDepartment(this);
    }
}
