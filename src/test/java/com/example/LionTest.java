
import com.example.Feline;
import com.example.Lion;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LionTest {

    @ParameterizedTest
    @CsvSource({"Самец,true", "Самка,false"})
    void maneDependsOnSex(String sex, boolean expected) throws Exception {
        Lion lion = new Lion(sex, mock(Feline.class));
        assertEquals(expected, lion.doesHaveMane());
    }

    @Test
    void ctor_wrongSex_throws() {
        assertThrows(Exception.class, () -> new Lion("Друид", new Feline()));
    }

    @Test
    void ctor_nullDependency_throws() {
        assertThrows(IllegalArgumentException.class, () -> new Lion("Самец", null));
    }

    @Test
    void getKittens_delegatesToFeline() throws Exception {
        Feline feline = mock(Feline.class);
        when(feline.getKittens()).thenReturn(2);

        Lion lion = new Lion("Самка", feline);
        assertEquals(2, lion.getKittens());
        verify(feline).getKittens();
    }

    @Test
    void getFood_predatorList() throws Exception {
        Feline feline = mock(Feline.class);
        when(feline.getFood("Хищник")).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Lion lion = new Lion("Самец", feline);
        assertEquals(List.of("Животные", "Птицы", "Рыба"), lion.getFood());
        verify(feline).getFood("Хищник");
    }

    @Test
    void family_delegatesToFeline() throws Exception {
        Feline feline = mock(Feline.class);
        when(feline.getFamily()).thenReturn("Кошачьи");

        Lion lion = new Lion("Самец", feline);
        assertEquals("Кошачьи", lion.getFamily());
        verify(feline).getFamily();
    }
}
