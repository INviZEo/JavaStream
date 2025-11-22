package org.example.topic1_lambdaexpressions.task2_stringmodifier;

public class StringModifierDemo {
    public static void main(String[] args) {
        StringModifier stringModifier = (a) -> a.toUpperCase() + "!";
        System.out.println(stringModifier.modify("Готово"));
    }
}
