package com.example;

/**
 * Первая реализация интерфейса {@link SomeInterface}.
 * Выводит символ "A" при вызове метода {@link #doSomething()}.
 * 
 * @see SomeInterface
 * @see OtherImpl
 */
public class SomeImpl implements SomeInterface {
    
    /**
     * Реализация метода интерфейса {@link SomeInterface#doSomething()}.
     * Выводит в консоль символ "A".
     */
    @Override
    public void doSomething() {
        System.out.println("A");
    }
}