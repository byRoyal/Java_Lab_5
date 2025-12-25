package com.example;

/**
 * Дополнительный интерфейс, представляющий другую функциональность.
 * Используется в качестве типа для второстепенных зависимостей.
 * 
 * @see SODoer
 * @see SomeBean
 */
public interface SomeOtherInterface {
    
    /**
     * Выполняет другое действие.
     * Реализация определяется в классе {@link SODoer}.
     */
    void doSomeOther();
}