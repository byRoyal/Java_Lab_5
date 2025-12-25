package com.example;

/**
 * Интерфейс, представляющий некоторую функциональность.
 * Используется в качестве типа для зависимостей, внедряемых через {@link Injector}.
 * 
 * @see SomeImpl
 * @see OtherImpl
 * @see SomeBean
 */
public interface SomeInterface {
    
    /**
     * Выполняет некоторое действие.
     * Конкретная реализация зависит от класса, реализующего интерфейс.
     */
    void doSomething();
}