package com.example;

/**
 * Демонстрационный класс, показывающий работу {@link Injector} и {@link EnhancedInjector}.
 * 
 * <p>Класс демонстрирует:
 * <ul>
 *   <li>Поведение объекта без внедрения зависимостей (NullPointerException)</li>
 *   <li>Корректную работу после внедрения зависимостей через {@link Injector}</li>
 *   <li>Альтернативное использование {@link EnhancedInjector}</li>
 * </ul>
 * 
 * @see Injector
 * @see EnhancedInjector
 * @see SomeBean
 */
public class Main {
    
    /**
     * Точка входа в приложение.
     * 
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        // Использование Injector
        SomeBean bean = new SomeBean();
        System.out.println("До инъекции:");
        try {
            bean.foo();
        } catch (NullPointerException e) {
            System.out.println("NPE: поля не инициализированы");
        }

        System.out.println("\nПосле инъекции:");
        bean = new Injector().inject(bean);
        bean.foo();

        // Альтернатива с EnhancedInjector
        System.out.println("\nС EnhancedInjector:");
        SomeBean bean2 = new EnhancedInjector().inject(new SomeBean());
        bean2.foo();
    }
}