package com.example.calculatrice_groupe1;

public enum TypeOperation {
    ADD("+"),
    SUBSTRACT("-"),
    DIVIDE("/"),
    MULTIPLY("x");

    private String symbole;

    TypeOperation(String s) {
        symbole=s;
    }

    public String getSymbole() {
        return symbole;
    }
}
