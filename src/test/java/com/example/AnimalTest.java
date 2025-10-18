import com.example.Animal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class AnimalTest {

    private final Animal animal = new Animal();

    @Test
    void herbivoreFood_ok() throws Exception {
        Assertions.assertEquals(List.of("Трава", "Различные растения"),
                animal.getFood("Травоядное"));
    }

    @Test
    void predatorFood_ok() throws Exception {
        Assertions.assertEquals(List.of("Животные", "Птицы", "Рыба"),
                animal.getFood("Хищник"));
    }

    @Test
    void unknownKind_throws() {
        Exception e = Assertions.assertThrows(Exception.class, () -> animal.getFood("Насекомое"));
        Assertions.assertTrue(e.getMessage().contains("Неизвестный вид животного"));
    }

    @Test
    void family_textStartsWith() {
        Assertions.assertTrue(animal.getFamily().startsWith("Существует несколько семейств"));
    }
}

