import java.util.HashMap;
import java.util.Map;

public class UserDto implements EntityDto {
    public String fullName;
    public String email;

    @Override
    public Map<String, Object> toFieldMap() {
        Map<String, Object> map = new HashMap<>();
        if (fullName != null) map.put("fullName", fullName);
        if (email != null) map.put("email", email);
        return map;
    }
}