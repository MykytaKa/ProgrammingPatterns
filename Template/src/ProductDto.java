import java.util.HashMap;
import java.util.Map;

public class ProductDto implements EntityDto {
    public String name;
    public Double price;

    @Override
    public Map<String, Object> toFieldMap() {
        Map<String, Object> map = new HashMap<>();
        if (name != null) map.put("name", name);
        if (price != null) map.put("price", price);
        return map;
    }
}
