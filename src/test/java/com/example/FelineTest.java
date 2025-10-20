package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FelineTest {

    @Test
    void eatMeat_returnsPredatorList() throws Exception {
        Feline f = new Feline();
        assertEquals(List.of("Животные", "Птицы", "Рыба"), f.eatMeat());
    }

    @Test
    void getFamily_isKoshachie() {
        assertEquals("Кошачьи", new Feline().getFamily());
    }

    @ParameterizedTest(name = "getKittens({0}) -> {0}")
    @CsvSource({"0","1","3","10"})
    void getKittens_param(int n) {
        assertEquals(n, new Feline().getKittens(n));
    }

    @Test
    @DisplayName("Отрицательное количество котят бросает IllegalArgumentException")
    void getKittens_negative_throws() {
        assertThrows(IllegalArgumentException.class, () -> new Feline().getKittens(-1));
    }

    @Test
    void getKittens_defaultIsOne() {
        assertEquals(1, new Feline().getKittens());
    }
}

