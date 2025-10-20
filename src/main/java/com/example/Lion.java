package com.example;

import java.util.List;

public class Lion {

    private final String sex;
    private final Feline feline;

    public Lion(String sex, Feline feline) throws Exception {
        if (!sex.equals("Самец") && !sex.equals("Самка")) {
            throw new Exception("Используйте допустимые значения пола: Самец или Самка");
        }
        this.sex = sex;
        this.feline = feline;
    }

    public int getKittens() {
        return feline.getKittens();
    }

    public List<String> getFood() throws Exception {
        return feline.getFood("Хищник");
    }

    public String getFamily() {
        return feline.getFamily();
    }

    public boolean doesHaveMane() {
        return sex.equals("Самец");
    }
}