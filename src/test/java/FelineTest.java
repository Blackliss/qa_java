import com.example.Feline;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;


@ExtendWith(MockitoExtension.class)
public class FelineTest {
    @Spy
    Feline feline;

    @Test
    void getFamilyReturnsCorrectName() {
        String expectedFamily = "Кошачьи";
        assertEquals(expectedFamily,feline.getFamily());
    }

    @Test
    void getKittensReturnsCorrectNumber() {
        Integer expectedNumber = 1;
        assertEquals(expectedNumber,feline. getKittens());
    }

    @ParameterizedTest
    @ValueSource(ints = { 10, 20, 30 })
    void getKittensWhenGivenNumberReturnsThatNumber(Integer argument) {
        Integer receivedCount = feline.getKittens(argument);
        Mockito.verify(feline).getKittens(argument);
        assertEquals(argument, receivedCount);
    }

    @Test
    void eatMeatReturnsPredatorFood(){
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        List<String> returnedFood = new ArrayList<>();
        try {
            returnedFood = feline.eatMeat();
        } catch (Exception e){
            System.out.printf("Ошибка при вызове метода feline.eatMeat: %s", e.getMessage());
            e.printStackTrace();
        }
        try {
            Mockito.verify(feline, Mockito.times(1)).getFood("Хищник");
        } catch (Exception e){
            System.out.printf("Ошибка при вызове метода feline.eatMeat при валидации ответа: %s", e.getMessage());
            e.printStackTrace();
        }
        assertEquals(expectedFood, returnedFood);
    }

    @Test
    void eatMeatNotReturnsHerbivorousFood(){
        List<String> notExpectedFood = List.of("Трава", "Различные растения");
        List<String> returnedFood = new ArrayList<>();
        try {
            returnedFood = feline.eatMeat();
        } catch (Exception e){
            System.out.printf("Ошибка при вызове метода feline.eatMeat: %s", e.getMessage());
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
}



