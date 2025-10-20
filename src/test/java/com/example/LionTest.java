package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class LionTest {
    @Mock
    private Feline feline;
    private Lion lion;

    @BeforeEach
    void setUp() throws Exception {
        MockitoAnnotations.openMocks(this);
        lion = new Lion("Самец", feline);
    }
    @Test
    void getKittens_delegatesToFeline() throws Exception {
        Feline feline = mock(Feline.class);
        when(feline.getKittens()).thenReturn(3);

        Lion lion = new Lion("Самец", feline);

        assertEquals(3, lion.getKittens());
        verify(feline).getKittens();
    }

    @Test
    void getFood_predatorList() throws Exception {
        Feline feline = mock(Feline.class);
        when(feline.getFood("Хищник")).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Lion lion = new Lion("Самка", feline);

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

    @Test
    void doesHaveMane_returnsTrueForMale() throws Exception {
        Feline feline = mock(Feline.class);
        Lion lion = new Lion("Самец", feline);
        assertEquals(true, lion.doesHaveMane());
    }

    @Test
    void doesHaveMane_returnsFalseForFemale() throws Exception {
        Feline feline = mock(Feline.class);
        Lion lion = new Lion("Самка", feline);
        assertEquals(false, lion.doesHaveMane());
    }
}