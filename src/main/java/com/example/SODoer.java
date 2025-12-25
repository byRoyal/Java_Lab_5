package com.example;

/**
 * Реализация интерфейса {@link SomeOtherInterface}.
 * Выводит символ "C" при вызове метода {@link #doSomeOther()}.
 * 
 * @see SomeOtherInterface
 */
public class SODoer implements SomeOtherInterface {
    
    /**
     * Реализация метода интерфейса {@link SomeOtherInterface#doSomeOther()}.
     * Выводит в консоль символ "C".
     */
    @Override
    public void doSomeOther() {
        System.out.println("C");
    }
}