public class Main {
    public static void main(String[] args) {
        Employee dev1 = new Employee("Junior Developer", 600.0);
        Employee dev2 = new Employee("Senior Developer", 3000.0);
        Employee hr1 = new Employee("HR Manager", 1600.0);

        Department itDepartment = new Department(new Employee[]{dev1, dev2});
        Department hrDepartment = new Department(new Employee[]{hr1});

        Company company = new Company(new Department[]{itDepartment, hrDepartment});

        ReportVisitor salaryReportVisitor = new SalaryReportVisitor();

        String companyReport = company.accept(salaryReportVisitor);
        String itDepartmentReport = itDepartment.accept(salaryReportVisitor);
    }
}