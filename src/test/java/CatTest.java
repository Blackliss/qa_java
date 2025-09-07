import com.example.Cat;
import com.example.Feline;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CatTest {
    @Spy
    Feline feline;

    @Test
    void getSoundReturnsCorrectSound() {
        Cat cat = new Cat(feline);
        String expectedSound = "Мяу";
        assertEquals(expectedSound,cat.getSound());
    }

    @Test
    void getFoodPredatorReturnsPredatorFood(){
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        try {
            assertEquals(expectedFood, new Cat(feline).getFood());
        } catch (Exception e){
            System.out.printf("Ошибка при вызове метода cat.getFood: %s", e.getMessage());
            e.printStackTrace();
        }
    }

    @Test
    void getFoodPredatorNotReturnsHerbivorousFood(){
        List<String> notExpectedFood = List.of("Трава", "Различные растения");
        try {
            assertNotEquals(notExpectedFood, new Cat(feline).getFood());
        } catch (Exception e){
            System.out.printf("Ошибка при вызове метода cat.getFood: %s", e.getMessage());
            e.printStackTrace();
        }
    }

    @Test
    void getFoodPredatorCheckExceptionText(){
        Cat cat = new Cat(feline);
        String expectedExceptionText = "Неизвестный вид животного, используйте значение Травоядное или Хищник";
        try {
            when(cat.getFood()).thenThrow(new Exception("Неизвестный вид животного, используйте значение Травоядное или Хищник"));
        } catch (Exception e){
            System.out.printf("Ошибка при вызове метода cat.getFood: %s", e.getMessage());
            e.printStackTrace();
        }
        Exception exception = assertThrows(Exception.class, () ->
            cat.getFood(), "Ожидается ошибка вида животного"
        );
        assertTrue(exception.getMessage().contains(expectedExceptionText));
    }
}
