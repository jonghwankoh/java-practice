import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;

public class GsonExample {
    public static void main(String[] args) {
        Gson gson = new Gson();

        Map<String, String> user = new HashMap<>();
        user.put("name", "John Doe");
        user.put("age", "30");

        String jsonString = gson.toJson(user);
        System.out.println("JSON String: " + jsonString);

        Map<String, String> parsedUser = gson.fromJson(jsonString, Map.class);
        System.out.println("Name: " + parsedUser.get("name"));
        System.out.println("Age: " + parsedUser.get("age"));
    }
}