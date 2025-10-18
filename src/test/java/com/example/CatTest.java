package com.example.Cat;

import com.example.Cat;
import com.example.Feline;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CatTest {

    @Test
    void sound_isMeow() {
        Cat cat = new Cat(mock(Feline.class));
        assertEquals("Мяу", cat.getSound());
    }

    @Test
    void family_delegatesToFeline() {
        Feline feline = mock(Feline.class);
        when(feline.getFamily()).thenReturn("Кошачьи");
        Cat cat = new Cat(feline);

        assertEquals("Кошачьи", cat.getFamily());
        verify(feline).getFamily();
    }

    @Test
    void food_delegatesToEatMeat() throws Exception {
        Feline feline = mock(Feline.class);
        when(feline.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Cat cat = new Cat(feline);
        assertEquals(List.of("Животные", "Птицы", "Рыба"), cat.getFood());
        verify(feline).eatMeat();
    }

    @Test
    void ctor_nullDependency_throws() {
        assertThrows(IllegalArgumentException.class, () -> new Cat(null));
    }
}
