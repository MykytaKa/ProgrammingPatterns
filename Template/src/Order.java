public class Order {
    private Long id;
    private String status;
    private double totalSum;

    public Order(Long id, String status, double totalSum) {
        this.id = id;
        this.status = status;
        this.totalSum = totalSum;
    }

    public Long getId() { return id; }
    public String getStatus() { return status; }
    public double getTotalSum() { return totalSum; }
    public void setStatus(String status) { this.status = status; }
}