import com.example.Cat;
import com.example.Feline;
import com.example.Lion;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class LionTest {
    @Spy
    Feline feline;

    @Test
    void createLionInstanceCheckException() {
        String expectedExceptionText = "Используйте допустимые значения пола животного - самей или самка";
        Exception exception = assertThrows(Exception.class, () ->
                new Lion("String", feline), "Ошибка при создании объекта Lion"
        );
        assertTrue(exception.getMessage().contains(expectedExceptionText));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Самец", "Самка"})
    void getKittensReturnsCorrectNumber(String sex) {
        Integer expectedResult = 1;
        try {
            assertEquals(expectedResult, new Lion(sex, feline).getKittens());
        } catch (Exception e) {
            System.out.printf("Ошибка при создании объекта Lion: %s", e.getMessage());
            e.printStackTrace();
        }
        Mockito.verify(feline, Mockito.times(1)).getKittens();
    }

    @ParameterizedTest
    @CsvSource({"Самец, true",
            "Самка, false"})
    void doesHaveManeCheckCorrectSex(String sex, Boolean expected) {
        try {
            assertEquals(expected, new Lion(sex, feline).doesHaveMane());
        } catch (Exception e) {
            System.out.printf("Ошибка при создании объекта Lion: %s", e.getMessage());
            e.printStackTrace();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"Самец", "Самка"})
    void getFoodPredatorReturnsPredatorFood(String sex){
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        List<String> returnedFood = new ArrayList<>();
        try {
            returnedFood = new Lion(sex, feline).getFood();
        } catch (Exception e){
            System.out.printf("Ошибка при вызове метода lion.getFood: %s", e.getMessage());
            e.printStackTrace();
        }
        try {
            Mockito.verify(feline, Mockito.times(1)).getFood("Хищник");
        } catch (Exception e){
            System.out.printf("Ошибка при вызове метода feline.getFood при валидации ответа: %s", e.getMessage());
            e.printStackTrace();
        }
        assertEquals(expectedFood, returnedFood);
    }

    @ParameterizedTest
    @ValueSource(strings = {"Самец", "Самка"})
    void getFoodPredatorNotReturnsHerbivorousFood(String sex){
        List<String> notExpectedFood = List.of("Трава", "Различные растения");
        List<String> returnedFood = new ArrayList<>();
        try {
            returnedFood = new Lion(sex, feline).getFood();
        } catch (Exception e){
            System.out.printf("Ошибка при вызове метода lion.getFood: %s", e.getMessage());
            e.printStackTrace();
        }
        try {
            Mockito.verify(feline, Mockito.times(1)).getFood("Хищник");
        } catch (Exception e){
            System.out.printf("Ошибка при вызове метода feline.eatMeat при валидации ответа: %s", e.getMessage());
            e.printStackTrace();
        }
        assertNotEquals(notExpectedFood, returnedFood);
    }

    @ParameterizedTest
    @ValueSource(strings = {"Самец", "Самка"})
    void getFoodPredatorCheckExceptionText(String sex){
        String expectedExceptionText = "Неизвестный вид животного, используйте значение Травоядное или Хищник";
        try {
            when(new Lion(sex, feline).getFood()).thenThrow(new Exception("Неизвестный вид животного, используйте значение Травоядное или Хищник"));
        } catch (Exception e){
            System.out.printf("Ошибка при вызове метода lion.getFood: %s", e.getMessage());
            e.printStackTrace();
        }
        Exception exception = assertThrows(Exception.class, () ->
            new Lion(sex, feline).getFood(), "Ожидается ошибка вида животного"
        );
        assertTrue(exception.getMessage().contains(expectedExceptionText));
    }

}