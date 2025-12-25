package com.example;

/**
 * Альтернативная реализация интерфейса {@link SomeInterface}.
 * Выводит символ "B" при вызове метода {@link #doSomething()}.
 * Может быть использована вместо {@link SomeImpl} через изменение конфигурации.
 * 
 * @see SomeInterface
 * @see SomeImpl
 */
public class OtherImpl implements SomeInterface {
    
    /**
     * Реализация метода интерфейса {@link SomeInterface#doSomething()}.
     * Выводит в консоль символ "B".
     */
    @Override
    public void doSomething() {
        System.out.println("B");
    }
}