import java.util.HashMap;
import java.util.Map;

public class OrderDto implements EntityDto {
    public String status;

    @Override
    public Map<String, Object> toFieldMap() {
        Map<String, Object> map = new HashMap<>();
        if (status != null) map.put("status", status);
        return map;
    }
}
