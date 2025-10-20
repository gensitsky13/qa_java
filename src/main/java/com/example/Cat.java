package com.example;

import java.util.List;

public class Cat {
    private final Feline feline;

    public Cat(Feline feline) {
        if (feline == null) {
            throw new IllegalArgumentException("Зависимость Feline не должна быть null");
        }
        this.feline = feline;
    }

    public String getSound() {
        return "Мяу";
    }

    public String getFamily() {
        return feline.getFamily();
    }

    public List<String> getFood() throws Exception {
        return feline.eatMeat();
    }
}

