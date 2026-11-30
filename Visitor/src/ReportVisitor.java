public interface ReportVisitor {
    String visitCompany(Company company);
    String visitDepartment(Department department);
    String visitEmployee(Employee employee);
}
