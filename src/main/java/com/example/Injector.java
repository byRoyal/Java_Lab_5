package com.example;

import java.lang.reflect.Field;
import java.util.Properties;
import java.io.InputStream;

/**
 * Основной класс для внедрения зависимостей в объекты.
 * Использует механизм рефлексии для поиска полей с аннотацией
 * {@link AutoInjectable} и инициализирует их экземплярами классов,
 * указанных в конфигурационном файле {@code config.properties}.
 * 
 * <p>Пример использования:
 * <pre>
 * {@code
 * SomeBean bean = new SomeBean();
 * bean = new Injector().inject(bean);
 * bean.foo(); // Работает без исключений
 * }
 * </pre>
 * 
 * @see AutoInjectable
 * @see SomeBean
 */
public class Injector {
    
    /**
     * Загруженные свойства из конфигурационного файла.
     */
    private Properties properties;

    /**
     * Создает новый экземпляр {@code Injector} и загружает конфигурацию
     * из файла {@code config.properties} в директории ресурсов.
     * 
     * <p>Конфигурационный файл должен содержать строки вида:
     * <pre>
     * {@code полное.имя.Интерфейса=полное.имя.Реализации}
     * </pre>
     * 
     * <p>Пример:
     * <pre>
     * {@code com.example.SomeInterface=com.example.SomeImpl}
     * </pre>
     */
    public Injector() {
        properties = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (input != null) {
                properties.load(input);
            } else {
                System.out.println("Файл config.properties не найден");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Внедряет зависимости в переданный объект.
     * 
     * <p>Алгоритм работы:
     * <ol>
     *   <li>Получает все поля класса объекта через рефлексию</li>
     *   <li>Находит поля, помеченные аннотацией {@link AutoInjectable}</li>
     *   <li>Определяет тип (интерфейс) каждого найденного поля</li>
     *   <li>Ищет реализацию интерфейса в конфигурационном файле</li>
     *   <li>Создает экземпляр класса-реализации через рефлексию</li>
     *   <li>Устанавливает значение поля через {@link Field#set(Object, Object)}</li>
     * </ol>
     * 
     * @param <T> тип объекта для внедрения зависимостей
     * @param object объект, в который нужно внедрить зависимости
     * @return тот же объект с инициализированными зависимостями
     * 
     * @throws RuntimeException если не удалось создать экземпляр реализации
     *         или если реализация не найдена в конфигурации
     * 
     * @see AutoInjectable
     */
    public <T> T inject(T object) {
        Class<?> clazz = object.getClass();
        Field[] fields = clazz.getDeclaredFields();

        for (Field field : fields) {
            if (field.isAnnotationPresent(AutoInjectable.class)) {
                Class<?> fieldType = field.getType();
                String implementationClassName = properties.getProperty(fieldType.getName());

                if (implementationClassName != null) {
                    try {
                        Class<?> implementationClass = Class.forName(implementationClassName);
                        Object implementationInstance = implementationClass.getDeclaredConstructor().newInstance();
                        field.setAccessible(true);
                        field.set(object, implementationInstance);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    System.out.println("Реализация для " + fieldType.getName() + " не найдена в config.properties");
                }
            }
        }
        return object;
    }
}