public class Company implements OrganizationElement {
    private Department[] departments;

    public Company(Department[] departments) {
        this.departments = departments;
    }

    public Department[] getDepartments() {
        return departments;
    }

    @Override
    public String accept(ReportVisitor visitor) {
        return visitor.visitCompany(this);
    }
}
