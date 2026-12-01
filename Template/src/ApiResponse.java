public class ApiResponse {
    private int statusCode;
    private String status;
    private String payloadJson;

    public ApiResponse(int statusCode, String status) {
        this.statusCode = statusCode;
        this.status = status;
    }

    public void setPayloadJson(String payloadJson) {
        this.payloadJson = payloadJson;
    }
}