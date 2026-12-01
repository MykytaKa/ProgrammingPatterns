public class JsonConverter {
    public String toJson(Order order) {
        return "{\"id\":" + order.getId() + ",\"status\":\"" + order.getStatus() + "\"}";
    }
}
