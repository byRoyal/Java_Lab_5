package com.example;

import java.lang.reflect.Field;
import java.util.Properties;
import java.io.InputStream;

/**
 * Улучшенная версия {@link Injector} со статической загрузкой конфигурации
 * и улучшенной обработкой ошибок.
 * 
 * <p>Основные улучшения по сравнению с {@link Injector}:
 * <ul>
 *   <li>Статическая загрузка конфигурации (один раз при загрузке класса)</li>
 *   <li>Более информативные сообщения об ошибках</li>
 *   <li>Явные исключения при отсутствии конфигурации</li>
 * </ul>
 * 
 * @see Injector
 * @see AutoInjectable
 */
public class EnhancedInjector {
    
    /**
     * Статически загруженные свойства из конфигурационного файла.
     */
    private static Properties properties;
    
    /**
     * Имя конфигурационного файла.
     */
    private static final String CONFIG_FILE = "config.properties";

    static {
        properties = new Properties();
        try (InputStream input = EnhancedInjector.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input != null) {
                properties.load(input);
            } else {
                System.err.println("Файл " + CONFIG_FILE + " не найден");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Внедряет зависимости в переданный объект.
     * 
     * @param <T> тип объекта для внедрения зависимостей
     * @param object объект, в который нужно внедрить зависимости
     * @return тот же объект с инициализированными зависимостями
     * 
     * @throws RuntimeException если реализация интерфейса не найдена
     *         в конфигурационном файле или не удалось создать экземпляр
     * 
     * @see #injectField(Object, Field)
     */
    public <T> T inject(T object) {
        for (Field field : object.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(AutoInjectable.class)) {
                injectField(object, field);
            }
        }
        return object;
    }

    /**
     * Внедряет зависимость в конкретное поле объекта.
     * 
     * @param target объект, содержащий поле
     * @param field поле для внедрения зависимости
     * 
     * @throws RuntimeException если реализация интерфейса не найдена
     *         или не удалось создать экземпляр класса
     */
    private void injectField(Object target, Field field) {
        String interfaceName = field.getType().getName();
        String implementationName = properties.getProperty(interfaceName);

        if (implementationName == null) {
            throw new RuntimeException("Не найдена реализация для интерфейса: " + interfaceName);
        }

        try {
            Object instance = Class.forName(implementationName).getDeclaredConstructor().newInstance();
            field.setAccessible(true);
            field.set(target, instance);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка создания экземпляра для " + implementationName, e);
        }
    }
}