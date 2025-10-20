package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CatTest {

    @Mock
    private Feline feline;
    @InjectMocks
    private Cat cat;
    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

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
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        when(feline.eatMeat()).thenReturn(expectedFood);
        Cat cat = new Cat(feline);
        assertEquals(expectedFood, cat.getFood());
    }

    @Test
    void constructor_nullDependency_throws() {
        assertThrows(IllegalArgumentException.class, () -> new Cat(null));
    }
}
