package Utils;

import java.io.FileReader;
import com.google.gson.Gson;

public class JsonUtils {

    public static <T> T readJson(String filePath, Class<T> clazz) {
        try {
            Gson gson = new Gson();
            FileReader reader = new FileReader(filePath);
            return gson.fromJson(reader, clazz);
        } catch (Exception e) {
            throw new RuntimeException("JSON read failed: " + e.getMessage());
        }
    }
}
