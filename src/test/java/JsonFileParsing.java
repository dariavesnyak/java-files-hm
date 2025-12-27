
import com.fasterxml.jackson.databind.ObjectMapper;
import model.Cats;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;


public class JsonFileParsing {

    @Test
    @DisplayName("Проверка json файла")
    public void testParseJson() throws IOException {
        File jsonFile = new File("src/test/resources/cats.json");
        ObjectMapper objectMapper = new ObjectMapper();
        Cats cats = objectMapper.readValue(jsonFile, Cats.class);
        Assertions.assertEquals("Мурзик", cats.getName());
    }
}
