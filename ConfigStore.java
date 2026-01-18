import java.util.LinkedHashMap;
import java.util.Map;

public class ConfigStore {
    public static void main(String[] args) {
        Map<String, String> cfg = new LinkedHashMap<>();
        cfg.put("theme", "dark");
        cfg.put("lang", "en");
        System.out.println(cfg);
    }
}
