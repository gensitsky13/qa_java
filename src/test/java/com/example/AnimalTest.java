package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

class AnimalTest {

    //private final Animal animal = new Animal();
    @Mock
    private Feline feline;
    @InjectMocks
    private  Animal animal;
    @BeforeEach
    void setUp(){

        MockitoAnnotations.openMocks(this);
    }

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
    void familyTextStartsWith() {
        Assertions.assertTrue(animal.getFamily().startsWith("Существует несколько семейств"));
    }
}

