package com.example;

/**
 * Демонстрационный класс, содержащий зависимости для внедрения.
 * Поля {@code field1} и {@code field2} должны быть инициализированы
 * с помощью {@link Injector} перед использованием метода {@link #foo()}.
 * 
 * @see AutoInjectable
 * @see Injector
 */
public class SomeBean {
    
    /**
     * Поле для внедрения зависимости типа {@link SomeInterface}.
     * Помечено аннотацией {@link AutoInjectable} для автоматической инициализации.
     */
    @AutoInjectable
    private SomeInterface field1;
    
    /**
     * Поле для внедрения зависимости типа {@link SomeOtherInterface}.
     * Помечено аннотацией {@link AutoInjectable} для автоматической инициализации.
     */
    @AutoInjectable
    private SomeOtherInterface field2;

    /**
     * Выполняет действия с использованием внедренных зависимостей.
     * Вызывает методы {@link SomeInterface#doSomething()} и
     * {@link SomeOtherInterface#doSomeOther()} на внедренных объектах.
     * 
     * @throws NullPointerException если поля {@code field1} или {@code field2}
     *         не были инициализированы через {@link Injector#inject(Object)}
     */
    public void foo() {
        field1.doSomething();
        field2.doSomeOther();
    }
}