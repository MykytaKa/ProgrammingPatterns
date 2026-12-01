import java.util.Map;

public class ValidationRulesTable {
    public boolean validateFields(String entityName, Map<String, Object> fields) {
        if (fields == null || fields.isEmpty()) {
            return false;
        }
        if ("Product".equals(entityName) && fields.containsKey("price")) {
            return (Double) fields.get("price") > 0;
        }
        return true;
    }
}