package org.example.topic1_lambdaexpressions.task4_filter;

@FunctionalInterface
public interface MyPredicate<T> {
    boolean test(T t);
}
